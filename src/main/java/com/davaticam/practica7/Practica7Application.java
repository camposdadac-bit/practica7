package com.davaticam.practica7;

import com.davaticam.practica7.test.TestAlumnoCurso;
import com.davaticam.practica7.test.TestModuloCurso;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practica7Application {

    public static void main(String[] args) {
        SpringApplication.run(Practica7Application.class, args);
    }

    @Bean
    public CommandLineRunner run (TestAlumnoCurso tfRunnerAlumnoCurso, TestModuloCurso tfRunnerModuloCurso){
        return args -> {
            tfRunnerAlumnoCurso.ejecutar();
            tfRunnerModuloCurso.ejecutar();
        };
    }

}
