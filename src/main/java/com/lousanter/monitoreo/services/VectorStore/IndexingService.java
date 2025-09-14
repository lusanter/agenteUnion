package com.lousanter.monitoreo.services.VectorStore;

import com.lousanter.monitoreo.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IndexingService {

    AsignacionService asignacionService;
    CargoService cargoService;
    CondicionLaboralService condicionLaboralService;
    DistritoService distritoService;
    EstudianteService estudianteService;
    EvaluacionService evaluacionService;
    FamiliaProductivaService familiaProductivaService;
    InstitucionService institucionService;
    MatriculaService matriculaService;
    NotaService notaService;
    PeriodoLectivoService periodoLectivoService;
    PersonalService personalService;
    PlanEstudioService planEstudioService;
    ProgramaEstudiosService programaEstudiosService;
    ProvinciaService provinciaService;
    RegionService regionService;
    UnidadDidacticaService unidadDidacticaService;

    @Autowired
    public IndexingService(AsignacionService asignacionService, CargoService cargoService, CondicionLaboralService condicionLaboralService, DistritoService distritoService, EstudianteService estudianteService, EvaluacionService evaluacionService, FamiliaProductivaService familiaProductivaService, InstitucionService institucionService, MatriculaService matriculaService, NotaService notaService, PeriodoLectivoService periodoLectivoService, PersonalService personalService, PlanEstudioService planEstudioService, ProgramaEstudiosService programaEstudiosService, ProvinciaService provinciaService, RegionService regionService, UnidadDidacticaService unidadDidacticaService) {
        this.asignacionService = asignacionService;
        this.cargoService = cargoService;
        this.condicionLaboralService = condicionLaboralService;
        this.distritoService = distritoService;
        this.estudianteService = estudianteService;
        this.evaluacionService = evaluacionService;
        this.familiaProductivaService = familiaProductivaService;
        this.institucionService = institucionService;
        this.matriculaService = matriculaService;
        this.notaService = notaService;
        this.periodoLectivoService = periodoLectivoService;
        this.personalService = personalService;
        this.planEstudioService = planEstudioService;
        this.programaEstudiosService = programaEstudiosService;
        this.provinciaService = provinciaService;
        this.regionService = regionService;
        this.unidadDidacticaService = unidadDidacticaService;
    }


    public void indexig(){

        periodoLectivoService.indexarTodo();
        personalService.indexarTodo();
        planEstudioService.indexarTodo();
        programaEstudiosService.indexarTodo();
        unidadDidacticaService.indexarTodo();
        asignacionService.indexarTodo();
        System.out.println("TERMINADO");

    }
}


