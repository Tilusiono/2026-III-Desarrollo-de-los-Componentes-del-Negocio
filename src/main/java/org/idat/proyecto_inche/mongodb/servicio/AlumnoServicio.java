package org.idat.proyecto_inche.mongodb.servicio;

import lombok.AllArgsConstructor;
import org.idat.proyecto_inche.mongodb.dto.response.NotasDTO;
import org.idat.proyecto_inche.mongodb.mapper.AlumnoMapper;
import org.idat.proyecto_inche.mongodb.modelo.Alumno;
import org.idat.proyecto_inche.mongodb.dto.response.AlumnoDTO;
import org.idat.proyecto_inche.mongodb.dto.response.DocenteResultDTO;
import org.idat.proyecto_inche.mongodb.modelo.Estado;
import org.idat.proyecto_inche.mongodb.repositorio.AlumnoRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
@AllArgsConstructor
public class AlumnoServicio {

    private final AlumnoRepositorio repositorio ;
/*
    public AlumnoServicio(AlumnoRepositorio repositorio) {
        this.repositorio = repositorio;
    }
*/

    public String registrarAlumno(Alumno alumno) {
        repositorio.save(alumno);
        return alumno.getId();
    }


    public Alumno actualizarAlumno(String id, Alumno alumno) {


        Optional<Alumno> alumnoBusqueda= repositorio.findById(id);
        if(alumnoBusqueda.isPresent()){
            alumno.setId(id);
            repositorio.save(alumno);
            return alumno;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Alumno no encontrado");
        //return null;
    }


    public List<Alumno> listarAlumnos() {
        return repositorio.findAll();
    }
    public Optional<Alumno> listarAlumno(String id) {
        return repositorio.findById(id);
    }

    public void eliminarAlumno(String id) {
        repositorio.deleteById(id);
    }

    public Optional<List<AlumnoDTO>> buscarPorCategoriaPorEstado(Integer categoria, Estado estado, NotasDTO notas) {

       // Optional<List<Alumno>> alumnos = repositorio.findByCategoriaAndEstado(categoria,estado);
        Optional<List<Alumno>> alumnos = repositorio.findByNPLessThanEqualOrNFLessThanEqual(notas.getNota1(),notas.getNota2());

        if(alumnos.isPresent()){
            List<AlumnoDTO> alumnosDTO = new ArrayList<>();
            for(Alumno alumno : alumnos.get()){
                alumnosDTO.add(AlumnoMapper.toDto(alumno));
            }
            return Optional.of(alumnosDTO);
        }
        return Optional.empty();
/*
        return alumnos.map(lista -> {
            List<AlumnoDTO> alumnosDto = new ArrayList<>();

            for (Alumno alumno : lista) {
                alumnosDto.add(AlumnoMapper.toDto(alumno));
            }

            return alumnosDto;
        });
  */
    }


    public List<DocenteResultDTO> reiniciarNotas() {
        List<Alumno> AlumnosEnGeneral = listarAlumnos();
        List<Alumno> alumnosModificados = new ArrayList<>();

        List<AlumnoDTO> alumnosDTOModificados = new ArrayList<>();
        List<AlumnoDTO> alumnosDTONoModificados = new ArrayList<>();
        for (Alumno alumno : AlumnosEnGeneral) {
            if(!alumno.getEstado().equals(Estado.ACTIVO)){
                alumno.setNF(0.0);
                alumno.setNP(0.0);
                alumnosModificados.add(alumno);
                alumnosDTOModificados.add(AlumnoMapper.toDto(alumno));
            }else{
                alumnosDTONoModificados.add(AlumnoMapper.toDto(alumno));
            }

        }
        repositorio.saveAll(alumnosModificados);
/*
        List<DocenteResultDTO>  alumnoResultDTOList = new ArrayList<>();
        alumnoResultDTOList.add( new DocenteResultDTO(alumnosDTOModificados,"Modificados"));
        alumnoResultDTOList.add( new DocenteResultDTO(alumnosDTONoModificados,"No Modificados"));
*/
        return  null;
    }


}
