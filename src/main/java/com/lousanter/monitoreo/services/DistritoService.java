package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Distrito;
import com.lousanter.monitoreo.repository.DistritoRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistritoService extends VectorStoreService<Distrito> {

    @Autowired
    private DistritoRepo distritoRepo;

    public DistritoService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Distrito save(Distrito distrito) {
        Distrito saved = distritoRepo.save(distrito);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        distritoRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Distrito findById(Integer id) {
        return distritoRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Distrito distrito) {
        return String.format("""
            idDistrito: %s
            Nombre: %s
            Provincia: [ Id: %s, Nombre: %s ]
        """,
                distrito.getId(),
                distrito.getNombre(),
                distrito.getProvincia() != null ? distrito.getProvincia().getId() : "null",
                distrito.getProvincia() != null ? distrito.getProvincia().getNombre() : "null"
        );
    }

    @Override
    protected String getTipo() {
        return "Distrito";
    }

    @Override
    protected Integer getId(Distrito distrito) {
        return distrito.getId();
    }

    public void indexarTodo() {
        List<Distrito> distritos = distritoRepo.findAll();
        for (Distrito d : distritos) {
            saveToVectorStore(d);
        }
    }
}
