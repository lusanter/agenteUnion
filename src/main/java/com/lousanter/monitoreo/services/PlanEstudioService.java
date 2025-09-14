package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.PlanEstudios;
import com.lousanter.monitoreo.repository.PlanEstudiosRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanEstudioService extends VectorStoreService<PlanEstudios> {

    @Autowired
    private PlanEstudiosRepo planRepo;

    public PlanEstudioService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public PlanEstudios save(PlanEstudios plan) {
        PlanEstudios saved = planRepo.save(plan);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        planRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public PlanEstudios findById(Integer id) {
        return planRepo.findById(id).orElse(null);
    }
    public List<PlanEstudios> findAll() {
        return planRepo.findAll();
    }
    @Override
    protected String buildContent(PlanEstudios plan) {
        return String.format("""
            idPlan: %s
            Nombre: %s
            Tipo de Plan: %s
        """, plan.getId(), plan.getNombre(), plan.getTipoPlan());
    }

    @Override
    protected String getTipo() {
        return "PlanEstudios";
    }

    @Override
    protected Integer getId(PlanEstudios plan) {
        return plan.getId();
    }

    public void indexarTodo() {
        List<PlanEstudios> planes = planRepo.findAll();
        for (PlanEstudios p : planes) {
            saveToVectorStore(p);
        }
    }
}
