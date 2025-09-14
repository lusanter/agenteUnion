package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Asignacion;
import com.lousanter.monitoreo.repository.AsignacionRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsignacionService extends VectorStoreService<Asignacion> {

    @Autowired
    private AsignacionRepo asignacionRepo;

    public AsignacionService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Asignacion save(Asignacion asignacion) {
        Asignacion saved = asignacionRepo.save(asignacion);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        asignacionRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Asignacion findById(Integer id) {
        return asignacionRepo.findById(id).orElse(null);
    }

    public void indexarTodo() {
        List<Asignacion> asignaciones = asignacionRepo.findAll();
        for (Asignacion a : asignaciones) {
            saveToVectorStore(a);
        }
    }

    @Override
    protected String buildContent(Asignacion a) {
        return String.format("""
            idAsignacion: %s
            Personal:[ Id: %s, Nombre: %s ]
            Periodo: [ Id: %s, Nombre: %s ]
            Cargo: [ Id: %s, Nombre: %s ]
            Institucion:[ Id: %s, Nombre: %s ]
        """, a.getId(),
                a.getPersonal().getId(), a.getPersonal().getNombres(),
                a.getPeriodo().getId(), a.getPeriodo().getNombre(),
                a.getCargo().getId(), a.getCargo().getNombre(),
                a.getInstitucion().getId(), a.getInstitucion().getNombre());
    }

    @Override
    protected String getTipo() {
        return "Asignacion";
    }

    @Override
    protected Integer getId(Asignacion a) {
        return a.getId();
    }
}

