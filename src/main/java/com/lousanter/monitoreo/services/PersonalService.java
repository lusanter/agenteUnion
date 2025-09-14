package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Personal;
import com.lousanter.monitoreo.repository.PersonalRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonalService extends VectorStoreService<Personal> {

    @Autowired
    private PersonalRepo personalRepo;

    public PersonalService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Personal save(Personal personal) {
        Personal saved = personalRepo.save(personal);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        personalRepo.deleteById(id);
        deleteFromVectorStore(id);
    }


    public List<Personal> findAll() {
        return personalRepo.findAll();
    }

    public Personal findById(Integer id) {
        return personalRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Personal personal) {
        return String.format("""
            idPersonal: %s
            DNI: %s
            Nombres: %s
            Apellidos: %s
            Condición Laboral: [ Id: %s, Nombre: %s ]
            Fecha Registro: %s
            Celular: %s
            Correo: %s
        """,
                personal.getId(),
                personal.getDni(),
                personal.getNombres(),
                personal.getApellidos(),
                personal.getCondicion() != null ? personal.getCondicion().getId() : "null",
                personal.getCondicion() != null ? personal.getCondicion().getNombre() : "null",
                personal.getFechaRegistro(),
                personal.getCelular(),
                personal.getCorreo()
        );
    }

    @Override
    protected String getTipo() {
        return "Personal";
    }

    @Override
    protected Integer getId(Personal personal) {
        return personal.getId();
    }

    public void indexarTodo() {
        List<Personal> personas = personalRepo.findAll();
        for (Personal p : personas) {
            saveToVectorStore(p);
        }
    }
}
