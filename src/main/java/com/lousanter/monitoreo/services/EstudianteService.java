package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Estudiante;
import com.lousanter.monitoreo.repository.EstudianteRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService extends VectorStoreService<Estudiante> {

    @Autowired
    private EstudianteRepo estudianteRepo;

    public EstudianteService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Estudiante save(Estudiante estudiante) {
        Estudiante saved = estudianteRepo.save(estudiante);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        estudianteRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Estudiante findById(Integer id) {
        return estudianteRepo.findById(id).orElse(null);
    }

    public List<Estudiante> findAll() {
        return estudianteRepo.findAll();
    }

    @Override
    protected String buildContent(Estudiante e) {
        return String.format("""
            idEstudiante: %s
            DNI: %s
            Nombres: %s
            Apellido Paterno: %s
            Apellido Materno: %s
            Fecha Nacimiento: %s
            Genero: %s
            Correo: %s
            Celular: %s
            Lengua Materna: %s
        """,
                e.getId(),
                e.getDni(),
                e.getNombres(),
                e.getApellidoPaterno(),
                e.getApellidoMaterno(),
                e.getFechaNacimiento(),
                e.getGenero(),
                e.getCorreo(),
                e.getCelular(),
                e.getLenguaMaterna()
        );
    }

    @Override
    protected String getTipo() {
        return "Estudiante";
    }

    @Override
    protected Integer getId(Estudiante e) {
        return e.getId();
    }

    public void indexarTodo() {
        List<Estudiante> estudiantes = estudianteRepo.findAll();
        for (Estudiante e : estudiantes) {
            saveToVectorStore(e);
        }
    }
}

