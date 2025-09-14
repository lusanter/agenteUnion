package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Institucion;
import com.lousanter.monitoreo.repository.InstitucionRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstitucionService extends VectorStoreService<Institucion> {

    @Autowired
    private InstitucionRepo institucionRepo;

    public InstitucionService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Institucion save(Institucion institucion) {
        Institucion saved = institucionRepo.save(institucion);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        institucionRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Institucion findById(Integer id) {
        return institucionRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Institucion i) {
        return String.format("""
            idInstitucion: %s
            Código Modular: %s
            Nombre: %s
            Tipo Gestión: %s
            Distrito: %s
            Provincia: %s
            Región: %s
        """,
                i.getId(),
                i.getCodigoModular(),
                i.getNombre(),
                i.getTipoGestion(),
                i.getDistrito() != null ? i.getDistrito().getNombre() : "null",
                i.getDistrito() != null && i.getDistrito().getProvincia() != null ? i.getDistrito().getProvincia().getNombre() : "null",
                i.getDistrito() != null && i.getDistrito().getProvincia() != null && i.getDistrito().getProvincia().getRegion() != null
                        ? i.getDistrito().getProvincia().getRegion().getNombre() : "null"
        );
    }

    @Override
    protected String getTipo() {
        return "Institucion";
    }

    @Override
    protected Integer getId(Institucion i) {
        return i.getId();
    }

    public void indexarTodo() {
        List<Institucion> instituciones = institucionRepo.findAll();
        for (Institucion i : instituciones) {
            saveToVectorStore(i);
        }
    }
}
