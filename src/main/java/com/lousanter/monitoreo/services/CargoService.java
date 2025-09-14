package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Cargo;
import com.lousanter.monitoreo.repository.CargoRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoService extends VectorStoreService<Cargo> {

    @Autowired
    CargoRepo cRepo;

    protected CargoService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Cargo save(Cargo cargo) {
        Cargo aSaved = cRepo.save(cargo);
        deleteFromVectorStore(cargo.getId());
        saveToVectorStore(aSaved);
        return aSaved;
    }

    private void delete(Integer id) {
        cRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Cargo findById(Integer id) {
        return cRepo.findById(id).orElse(null);
    }

    public void indexarTodo() {
        List<Cargo> cargos = cRepo.findAll();
        for (Cargo cargo : cargos) {
            saveToVectorStore(cargo);
        }
    }

    @Override
    protected String buildContent(Cargo entity) {
        return String.format("""
            idCargo: %s
            Nombre: %s
        """, entity.getId(), entity.getNombre());
    }

    @Override
    protected String getTipo() {
        return "Cargo";
    }

    @Override
    protected Integer getId(Cargo entity) {
        return entity.getId();
    }
}
