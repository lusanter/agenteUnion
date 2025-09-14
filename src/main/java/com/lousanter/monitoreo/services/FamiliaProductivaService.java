package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.FamiliaProductiva;
import com.lousanter.monitoreo.repository.FamiliaProductivaRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FamiliaProductivaService extends VectorStoreService<FamiliaProductiva> {

    @Autowired
    private FamiliaProductivaRepo familiaProductivaRepo;

    public FamiliaProductivaService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public FamiliaProductiva save(FamiliaProductiva familia) {
        FamiliaProductiva saved = familiaProductivaRepo.save(familia);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public List<FamiliaProductiva> findAll() {
        return familiaProductivaRepo.findAll();
    }

    public void delete(Integer id) {
        familiaProductivaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public FamiliaProductiva findById(Integer id) {
        return familiaProductivaRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(FamiliaProductiva f) {
        return String.format("""
            idFamiliaProductiva: %s
            Código: %s
            Nombre: %s
        """, f.getId(), f.getCodigo(), f.getNombre());
    }

    @Override
    protected String getTipo() {
        return "FamiliaProductiva";
    }

    @Override
    protected Integer getId(FamiliaProductiva f) {
        return f.getId();
    }

    public void indexarTodo() {
        List<FamiliaProductiva> familias = familiaProductivaRepo.findAll();
        for (FamiliaProductiva f : familias) {
            saveToVectorStore(f);
        }
    }
}
