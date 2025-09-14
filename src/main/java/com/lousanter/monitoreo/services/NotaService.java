package com.lousanter.monitoreo.services;


import com.lousanter.monitoreo.model.Nota;
import com.lousanter.monitoreo.repository.NotaRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService extends VectorStoreService<Nota> {

    @Autowired
    private NotaRepo notaRepo;

    public NotaService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Nota save(Nota nota) {
        Nota saved = notaRepo.save(nota);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        notaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Nota findById(Integer id) {
        return notaRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Nota nota) {
        return String.format("""
            idNota: %s
            Nota: %s
            Estudiante: [ id: %s, Nombre: %s %s ]
            Evaluación: [ ProgramaId: %s, UnidadDidactica: %s ]
        """,
                nota.getId(),
                nota.getNota(),
                nota.getEstudiante() != null ? nota.getEstudiante().getId() : "null",
                nota.getEstudiante() != null ? nota.getEstudiante().getNombres() : "null",
                nota.getEstudiante() != null ? (nota.getEstudiante().getApellidoPaterno() + nota.getEstudiante().getApellidoMaterno()) : "null",
                nota.getEvaluacion() != null ? nota.getEvaluacion().getPrograma().getId() : "null",
                nota.getEvaluacion() != null ? nota.getEvaluacion().getUnidadDidactica().getNombre() : "null"
        );
    }

    @Override
    protected String getTipo() {
        return "Nota";
    }

    @Override
    protected Integer getId(Nota nota) {
        return nota.getId();
    }

    public void indexarTodo() {
        List<Nota> lista = notaRepo.findAll();
        for (Nota p : lista) {
            if (p.getId() > 1302) {
                saveToVectorStore(p);
            }
        }
    }

}

