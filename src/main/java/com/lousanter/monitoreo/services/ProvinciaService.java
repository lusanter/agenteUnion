package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Provincia;
import com.lousanter.monitoreo.repository.ProvinciaRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProvinciaService extends VectorStoreService<Provincia> {

    @Autowired
    private ProvinciaRepo provinciaRepo;

    public ProvinciaService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Provincia save(Provincia provincia) {
        Provincia saved = provinciaRepo.save(provincia);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        provinciaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Provincia findById(Integer id) {
        return provinciaRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Provincia provincia) {
        return String.format("""
            idProvincia: %s
            Nombre: %s
            Región: [ Id: %s, Nombre: %s ]
        """,
                provincia.getId(),
                provincia.getNombre(),
                provincia.getRegion() != null ? provincia.getRegion().getId() : "null",
                provincia.getRegion() != null ? provincia.getRegion().getNombre() : "null"
        );
    }

    @Override
    protected String getTipo() {
        return "Provincia";
    }

    @Override
    protected Integer getId(Provincia provincia) {
        return provincia.getId();
    }

    public void indexarTodo() {
        List<Provincia> provincias = provinciaRepo.findAll();
        for (Provincia p : provincias) {
            saveToVectorStore(p);
        }
    }
}
