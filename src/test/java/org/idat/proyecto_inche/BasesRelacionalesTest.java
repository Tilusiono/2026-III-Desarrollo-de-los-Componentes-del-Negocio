package org.idat.proyecto_inche;

import org.idat.proyecto_inche.mysql.modelo.Curso;
import org.idat.proyecto_inche.mysql.repositorio.CursoRepositorio;
import org.idat.proyecto_inche.sqlserver.modelo.Asistencia;
import org.idat.proyecto_inche.sqlserver.repositorio.AsistenciaRepositorio;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BasesRelacionalesTest {

    @Autowired CursoRepositorio cursos;
    @Autowired AsistenciaRepositorio asistencias;

    @Test
    void mysqlGuardaYLee() {
        Curso c = new Curso();
        c.setNombre("Prueba MySQL");
        c.setCreditos(4);
        Curso guardado = cursos.save(c);
        assertNotNull(guardado.getId());
        assertEquals("Prueba MySQL", cursos.findById(guardado.getId()).orElseThrow().getNombre());
        cursos.deleteById(guardado.getId());
    }

    @Test
    void sqlServerGuardaYLee() {
        Asistencia a = new Asistencia();
        a.setAlumnoId("alumno-prueba");
        a.setFecha(LocalDate.now());
        a.setPresente(true);
        Asistencia guardada = asistencias.save(a);
        assertNotNull(guardada.getId());
        assertTrue(asistencias.findById(guardada.getId()).orElseThrow().getPresente());
        asistencias.deleteById(guardada.getId());
    }
}
