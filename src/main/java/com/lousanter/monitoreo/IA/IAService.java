package com.lousanter.monitoreo.IA;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class IAService {

    private final ChatClient chatClient;
    private final ChatMemory memoria;
    private final AiTools aiTools;
    private final VectorStore vectorStore;

    @Autowired
    public IAService(ChatClient.Builder builder, VectorStore vectorStore, AiTools aiTools) {
        this.vectorStore = vectorStore;
        this.aiTools = aiTools;
        this.memoria = MessageWindowChatMemory.builder().build();

        QuestionAnswerAdvisor qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .similarityThreshold(0.70d)
                        .topK(100)
                        .build())
                .build();

        this.chatClient = builder
                .defaultAdvisors(
                        qaAdvisor,
                        MessageChatMemoryAdvisor.builder(memoria).build()
                ).defaultSystem("""
                            ERES UN AGENTE DEL INSTITUTO DE EDUCACION SUPERIOR TECNOLOGICA 'LA UNION'

                            IMPORTANTE:
                            Requisitos de matrícula
                            PAGO DE DERECHO: S/. 175.00
                            CUENTA RECAUDADORA

                            Copia del D.N.I legalizada del postulante y/o carnet de extranjería o pasaporte (si en caso es menor de edad se le solicitará la copia de D.N.I a su padre – madre de familia o apoderado debidamente legalizado).
                            Copia de Certificado de estudios secundario visado por la Dirección Regional de Educación o UGEL correspondiente.
                            Tener el calificativo de admitido en el programa Q10
                            Partida de nacimiento original legalizada
                            Certificado de salud
                            Antecedentes policiales
                            Marzo – Abril 2026
                            Inicio de clases 1º periodo modular
                             25/ marzo / 2026
                        
                            Ratificación de matrícula II 2026
                            Del 05 al 16 de agosto del 2026
                        
                            Inicio de clases 2do periodo modular
                            26 / agosto / 2026
                        """ )
                .build();
    }

    public String procesar(String prompt) {
        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }

    public String procesarConVectorStore(String mensaje, String id) {
        String contenido = """
        Responde de manera adecuada segun tu contexto la siguiente petición del usuario:
        {mensaje}
        no uses markdown, no recomiendes informacion innesesaria, no me digas si tienes o no acceso a cierta informacion
        """;

        PromptTemplate promptTemplate = new PromptTemplate(contenido);

        Prompt pr = promptTemplate.create(Map.of("mensaje", mensaje));

        return chatClient.prompt(pr)
                .advisors(a-> a.param(ChatMemory.CONVERSATION_ID, id))
                .tools(aiTools)
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .call()
                .content();
    }
}
