package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Matricula;
import com.lousanter.monitoreo.repository.MatriculaRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService extends VectorStoreService<Matricula> {

    @Autowired
    private MatriculaRepo matriculaRepo;

    public MatriculaService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Matricula save(Matricula matricula) {
        Matricula saved = matriculaRepo.save(matricula);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        matriculaRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Matricula findById(Integer id) {
        return matriculaRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Matricula m) {
        return String.format("""
            idMatricula: %s
            Estudiante: [id: %s, nombre: %s %s]
            Periodo: [Id: %s, Nombre: %s]
            Institución: %s
            Programa de Estudios: [Id: %s, Nombre: %s]
            Ciclo Relativo: %s
            Estado Matrícula: %s
            Estado Periodo: %s
            Fecha de Ingreso: %s
        """,
                m.getId(),
                m.getEstudiante() != null ? m.getEstudiante().getId() : "null",
                m.getEstudiante() != null ? m.getEstudiante().getNombres() : "",
                m.getEstudiante() != null ? (m.getEstudiante().getApellidoPaterno() + m.getEstudiante().getApellidoMaterno()) : "",
                m.getPeriodo() != null ? m.getPeriodo().getId() : "null",
                m.getPeriodo() != null ? m.getPeriodo().getNombre() : "null",
                m.getInstitucion() != null ? m.getInstitucion().getNombre() : "null",
                m.getProgramaEstudios() != null ? m.getProgramaEstudios().getId() : "null",
                m.getProgramaEstudios() != null ? m.getProgramaEstudios().getNombre() : "null",
                m.getCicloRelativo(),
                m.getEstadoMatricula(),
                m.getEstadoPeriodo(),
                m.getFechaIngreso()
        );
    }

    @Override
    protected String getTipo() {
        return "Matricula";
    }

    @Override
    protected Integer getId(Matricula m) {
        return m.getId();
    }

    public void indexarTodo() {
        List<Matricula> matriculas = matriculaRepo.findAll();
        for (Matricula m : matriculas) {
            saveToVectorStore(m);
        }
    }
}
