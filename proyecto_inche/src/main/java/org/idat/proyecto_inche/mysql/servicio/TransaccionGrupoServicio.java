package org.idat.proyecto_inche.mysql.servicio;

import org.idat.proyecto_inche.mysql.dto.request.RegistrarGrupoCompletoRequest;
import org.idat.proyecto_inche.mysql.dto.response.GrupoCompletoResultDTO;
import org.idat.proyecto_inche.mysql.modelo.DetalleGrupo;
import org.idat.proyecto_inche.mysql.modelo.Grupo;
import org.idat.proyecto_inche.mysql.repositorio.GrupoRepositorio;
import org.idat.proyecto_inche.mysql.repositorio.DetalleGrupoRepositorio;
import org.idat.proyecto_inche.mysql.repositorio.HorarioGrupoRepositorio;
import org.idat.proyecto_inche.mysql.repositorio.SalonRepositorio;
import org.idat.proyecto_inche.mysql.repositorio.GrupoSalonRepositorio;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;


@Service
public class TransaccionGrupoServicio {

    private final GrupoRepositorio grupoRepositorio;
    private final DetalleGrupoRepositorio detalleRepositorio;
    private final HorarioGrupoRepositorio horarioRepositorio;
    private final SalonRepositorio salonRepositorio;
    private final GrupoSalonRepositorio grupoSalonRepositorio;
    private final TransactionTemplate transactionTemplate;

    public TransaccionGrupoServicio(GrupoRepositorio grupoRepositorio, DetalleGrupoRepositorio detalleRepositorio,
                                    HorarioGrupoRepositorio horarioRepositorio, SalonRepositorio salonRepositorio,
                                    GrupoSalonRepositorio grupoSalonRepositorio, TransactionTemplate transactionTemplate) {
        this.grupoRepositorio = grupoRepositorio;
        this.detalleRepositorio = detalleRepositorio;
        this.horarioRepositorio = horarioRepositorio;
        this.salonRepositorio = salonRepositorio;
        this.grupoSalonRepositorio = grupoSalonRepositorio;
        this.transactionTemplate = transactionTemplate;
    }

    @Transactional(transactionManager = "mysqlTransactionManager", rollbackFor = Exception.class)
    public GrupoCompletoResultDTO registrarGrupoCompleto(RegistrarGrupoCompletoRequest request){

      try {
          Grupo g = new Grupo();
          g.setNombre(request.nombre());
          g.setDescripcion(request.descripcion());
          g.setDocenteId(request.docenteId());
          g =grupoRepositorio.save(g);

          System.out.println("guardo grupo");
          DetalleGrupo dg= new DetalleGrupo();
          dg.setGrupo(g);
          dg.setPeriodo(request.periodo());
          dg.setVacantes(request.vacantes());
          dg.setObservaciones(request.observaciones());
          dg =detalleRepositorio.save(dg);

          System.out.println("guardo  deta grupo");

          return new GrupoCompletoResultDTO(g.getId(),dg.getGrupoId(),null,null,"Transaccion simple");

      }catch (Exception e){
          System.err.println("Logger"+ e.getMessage());
          throw e;
      }
    }


}
