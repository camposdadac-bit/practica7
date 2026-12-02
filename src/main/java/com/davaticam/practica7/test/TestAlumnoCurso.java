package com.davaticam.practica7.test;

import com.davaticam.practica7.model.Alumno;
import com.davaticam.practica7.model.Curso;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestAlumnoCurso {
    private static final Logger logger = LoggerFactory.getLogger(TestAlumnoCurso.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar(){
        logger.info("TEST RELACIÓN ALUMNO - CURSO ");

        Curso curso = entityManager.find(Curso.class,3);
        logger.info("El curso recuperado es: {}", curso.toString());

        logger.info(curso.showAlumnos());

        logger.info("Añadiendo alumno");
        Alumno alumno = new Alumno(1001,"Paula","Malavia Peruga", "paula@gmail.com", 10.0, curso);
        curso.addAlumno(alumno);
        entityManager.persist(alumno);
        entityManager.flush();

        logger.info("Curso asignado a {} (NIA{}): {} ", alumno.getNombre(), alumno.getNia(),alumno.getCurso().getNombre());

        Curso curso2 = entityManager.find(Curso.class, 2);
        curso.removeAlumno(alumno);
        curso2.addAlumno(alumno);
        entityManager.flush();

        logger.info("Despues de el traslado -> Curso de {}: {}", alumno.getNombre(),alumno.getCurso().getNombre());
        logger.info(curso.showAlumnos());
        logger.info(curso2.showAlumnos());

    }
}
