package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.PeriodoLectivo;
import com.lousanter.monitoreo.repository.PeriodoLectivoRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeriodoLectivoService extends VectorStoreService<PeriodoLectivo> {

    @Autowired
    private PeriodoLectivoRepo repo;

    public PeriodoLectivoService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public PeriodoLectivo save(PeriodoLectivo periodo) {
        PeriodoLectivo saved = repo.save(periodo);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        repo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public PeriodoLectivo findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(PeriodoLectivo p) {
        return String.format("""
            idPeriodo: %s
            Nombre: %s
        """, p.getId(), p.getNombre());
    }

    public List<PeriodoLectivo> findAll() {
        return repo.findAll();
    }

    @Override
    protected String getTipo() {
        return "PeriodoLectivo";
    }

    @Override
    protected Integer getId(PeriodoLectivo p) {
        return p.getId();
    }

    public void indexarTodo() {
        List<PeriodoLectivo> lista = repo.findAll();
        for (PeriodoLectivo p : lista) {
            saveToVectorStore(p);
        }
    }
}
