package com.lousanter.monitoreo.services;


import com.lousanter.monitoreo.model.ProgramaEstudios;
import com.lousanter.monitoreo.repository.ProgramaEstudiosRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramaEstudiosService extends VectorStoreService<ProgramaEstudios> {

    @Autowired
    private ProgramaEstudiosRepo programaRepo;

    public ProgramaEstudiosService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public ProgramaEstudios save(ProgramaEstudios programa) {
        ProgramaEstudios saved = programaRepo.save(programa);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        programaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public ProgramaEstudios findById(Integer id) {
        return programaRepo.findById(id).orElse(null);
    }
    public List<ProgramaEstudios> findAll() {
        return programaRepo.findAll();
    }
    @Override
    protected String buildContent(ProgramaEstudios programa) {
        return String.format("""
            idProgramaEstudios: %s
            Nombre: %s
            Institución: [ Id: %s, Nombre: %s ]
            Familia Productiva: [ Id: %s, Nombre: %s ]
            Plan de Estudios: [ Id: %s, Nombre: %s ]
        """,
                programa.getId(),
                programa.getNombre(),
                programa.getInstitucion() != null ? programa.getInstitucion().getId() : "null",
                programa.getInstitucion() != null ? programa.getInstitucion().getNombre() : "null",
                programa.getFamilia() != null ? programa.getFamilia().getId() : "null",
                programa.getFamilia() != null ? programa.getFamilia().getNombre() : "null",
                programa.getPlan() != null ? programa.getPlan().getId() : "null",
                programa.getPlan() != null ? programa.getPlan().getNombre() : "null"
        );
    }

    @Override
    protected String getTipo() {
        return "ProgramaEstudios";
    }

    @Override
    protected Integer getId(ProgramaEstudios programa) {
        return programa.getId();
    }

    public void indexarTodo() {
        List<ProgramaEstudios> programas = programaRepo.findAll();
        for (ProgramaEstudios p : programas) {
            saveToVectorStore(p);
        }
    }
}
