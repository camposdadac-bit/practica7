package com.davaticam.practica7.test;

import com.davaticam.practica7.model.Curso;
import com.davaticam.practica7.model.Modulo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestModuloCurso {
    private static final Logger logger = LoggerFactory.getLogger(TestModuloCurso.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar(){
        logger.info("TEST RELACIÓN MODULO - CURSO ");

        Curso curso = entityManager.find(Curso.class,3);
        logger.info("Curso recuperado : {}", curso.toString());
        logger.info(curso.showModulos());

        Modulo modulo = entityManager.find(Modulo.class,2);

        curso.addModulo(modulo);
        entityManager.flush();

        logger.info(modulo.showCursos());

        curso.removeModulo(modulo);
        entityManager.flush();
        logger.info("Despues de quitar las asocicación {}: {}", modulo.getCodigo(), curso.showModulos());
    }

}
