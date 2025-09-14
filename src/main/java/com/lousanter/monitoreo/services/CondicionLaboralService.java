package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.CondicionLaboral;
import com.lousanter.monitoreo.repository.CondicionLaboralRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CondicionLaboralService extends VectorStoreService<CondicionLaboral> {

    @Autowired
    private CondicionLaboralRepo condicionRepo;

    public CondicionLaboralService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public CondicionLaboral save(CondicionLaboral condicion) {
        CondicionLaboral saved = condicionRepo.save(condicion);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        condicionRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public CondicionLaboral findById(Integer id) {
        return condicionRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(CondicionLaboral condicion) {
        return String.format("""
            idCondicionLaboral: %s
            Nombre: %s
        """, condicion.getId(), condicion.getNombre());
    }

    @Override
    protected String getTipo() {
        return "CondicionLaboral";
    }

    @Override
    protected Integer getId(CondicionLaboral condicion) {
        return condicion.getId();
    }

    public void indexarTodo() {
        List<CondicionLaboral> condiciones = condicionRepo.findAll();
        for (CondicionLaboral c : condiciones) {
            saveToVectorStore(c);
        }
    }
}
