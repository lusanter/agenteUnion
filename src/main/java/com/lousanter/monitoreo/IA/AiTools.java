package com.lousanter.monitoreo.IA;

import com.lousanter.monitoreo.model.Matricula;
import com.lousanter.monitoreo.repository.*;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class AiTools {

    private final EstudianteRepo estudianteRepo;
    private final NotaRepo notaRepo;
    private final MatriculaRepo matriculaRepo;
    private final PersonalRepo personalRepo;
    private final PeriodoLectivoRepo periodoLectivoRepo;
    private final UnidadDidacticaRepo unidadDidacticaRepo;
    private final PlanEstudiosRepo planEstudiosRepo;
    private final ProgramaEstudiosRepo programaEstudiosRepo;
    private final EvaluacionRepo evaluacionRepo;
    private final InstitucionRepo institucionRepo;
    private final AsignacionRepo asignacionRepo;

    @Autowired
    public AiTools(EstudianteRepo estudianteRepo, NotaRepo notaRepo,
                   MatriculaRepo matriculaRepo, PersonalRepo personalRepo,
                   PeriodoLectivoRepo periodoLectivoRepo, UnidadDidacticaRepo unidadDidacticaRepo,
                   PlanEstudiosRepo planEstudiosRepo, ProgramaEstudiosRepo programaEstudiosRepo,
                   EvaluacionRepo evaluacionRepo, InstitucionRepo institucionRepo
    , AsignacionRepo asignacionRepo) {
        this.institucionRepo = institucionRepo;
        this.estudianteRepo = estudianteRepo;
        this.notaRepo = notaRepo;
        this.matriculaRepo = matriculaRepo;
        this.personalRepo = personalRepo;
        this.periodoLectivoRepo = periodoLectivoRepo;
        this.unidadDidacticaRepo = unidadDidacticaRepo;
        this.planEstudiosRepo = planEstudiosRepo;
        this.programaEstudiosRepo = programaEstudiosRepo;
        this.evaluacionRepo = evaluacionRepo;
        this.asignacionRepo = asignacionRepo;
    }

    @Tool(description = "Devuelve informacion de la institucion como el nombre")
    public String nombreInstitucional() {
        return institucionRepo.findAll().toString();
    }

    @Tool(description = "devulve todos los personales y sus cargos")
    public Set<Object[]> obtenerCargoPersonalPeriodo(){
        return asignacionRepo.obtenerCargoPersonalPeriodo();
    }

    @Tool(description = "devuelve EL DIRECTOR de la institucion")
    public Set<Object[]> obtenerDirectoresPorPeriodo(){
        return asignacionRepo.obtenerDirectoresPorPeriodo();
    }

    @Tool(description = "devuelve los secretarios y en que periodos tubieron actividad")
    public Set<Object[]> obtenerSecretariosPorPeriodo(){
        return asignacionRepo.obtenerSecretariosPorPeriodo();
    }

    @Tool(description = "devuelve los docentes y en que periodos tubieron actividad")
    public Set<Object[]> obtenerDocentesPorPeriodos(){
        return asignacionRepo.obtenerDocentesPorPeriodo();
    }
    @Tool(description = "Devuelve la cantidad total de estudiantes registrados en la base de datos.")
    public String totalEstudiantes() {
        return String.valueOf(estudianteRepo.count());
    }

    @Tool(description = "Devuelve los informacion completa de un estudiante")
    public String buscarEstudianteDni(@ToolParam String dni) {
        return estudianteRepo.findByDni(dni).toString();
    }

    @Tool(description = "Devuelve la lista de matrículas asociadas al estudiante identificado por su DNI.")
    public List<Matricula> buscarMatriculaDni(@ToolParam String dni) {
        return matriculaRepo.findByDniEstudiante(dni);
    }

    @Tool(description = "devuelve los datos de un docente usando su DNI.")
    public String buscarDocentePorDni(@ToolParam String dni) {
        return personalRepo.findByDni(dni).toString();
    }

    @Tool(description = "Lista todos los docentes registrados en el sistema.")
    public String listarDocentes() {
        return personalRepo.findAll().toString();
    }
    @Tool(description = "contar docentes")
    public long contarDocentes(){
        return personalRepo.count();
    }

    @Tool(description = "Devuelve una lista completa de todos los planes de estudios registrados.")
    public String listarPlanesEstudios() {
        return planEstudiosRepo.findAll().toString();
    }

    @Tool(description = "Devuelve todos los programas de estudios disponibles.")
    public String listarProgramas() {
        return programaEstudiosRepo.findAll().toString();
    }

    @Tool(description = "Devuelve todos los periodos lectivos registrados")
    public String listarPeriodos() {
        return periodoLectivoRepo.findAll().toString();
    }

    @Tool(description = "Devuelve la cantidad total de periodos lectivos registrados")
    public String contarPeriodos() {
        return String.valueOf(periodoLectivoRepo.count());
    }




}
