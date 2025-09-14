package com.lousanter.monitoreo.services;
import com.lousanter.monitoreo.model.UnidadDidactica;
import com.lousanter.monitoreo.repository.UnidadDidacticaRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnidadDidacticaService extends VectorStoreService<UnidadDidactica> {

    @Autowired
    private UnidadDidacticaRepo unidadDidacticaRepo;

    public UnidadDidacticaService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public UnidadDidactica save(UnidadDidactica unidad) {
        UnidadDidactica saved = unidadDidacticaRepo.save(unidad);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public List<UnidadDidactica> findAll(){
        return unidadDidacticaRepo.findAll();
    }

    public void delete(Integer id) {
        unidadDidacticaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public UnidadDidactica findById(Integer id) {
        return unidadDidacticaRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(UnidadDidactica unidad) {
        return String.format("""
            idUnidadDidactica: %s
            Nombre: %s
            Periodo Académico: %s
        """, unidad.getId(), unidad.getNombre(), unidad.getPeriodoAcademico());
    }

    @Override
    protected String getTipo() {
        return "UnidadDidactica";
    }

    @Override
    protected Integer getId(UnidadDidactica unidad) {
        return unidad.getId();
    }

    public void indexarTodo() {
        List<UnidadDidactica> unidades = unidadDidacticaRepo.findAll();
        for (UnidadDidactica u : unidades) {
            saveToVectorStore(u);
        }
    }
}
