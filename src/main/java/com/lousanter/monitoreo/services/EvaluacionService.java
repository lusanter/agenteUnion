package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Evaluacion;
import com.lousanter.monitoreo.repository.EvaluacionRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService extends VectorStoreService<Evaluacion> {

    @Autowired
    private EvaluacionRepo evaluacionRepo;

    public EvaluacionService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Evaluacion save(Evaluacion evaluacion) {
        Evaluacion saved = evaluacionRepo.save(evaluacion);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        evaluacionRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Evaluacion findById(Integer id) {
        return evaluacionRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Evaluacion e) {
        return String.format("""
            idEvaluacion: %s
            Turno: %s
            Programa de Estudios: %s
            Unidad Didáctica: %s
        """,
                e.getId(),
                e.getTurno(),
                e.getPrograma() != null ? e.getPrograma().getNombre() : "Sin programa",
                e.getUnidadDidactica() != null ? e.getUnidadDidactica().getNombre() : "Sin unidad"
        );
    }

    @Override
    protected String getTipo() {
        return "Evaluacion";
    }

    @Override
    protected Integer getId(Evaluacion e) {
        return e.getId();
    }

    public void indexarTodo() {
        List<Evaluacion> evaluaciones = evaluacionRepo.findAll();
        for (Evaluacion e : evaluaciones) {
            saveToVectorStore(e);
        }
    }
}
