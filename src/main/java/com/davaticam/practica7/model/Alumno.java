package com.davaticam.practica7.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name= "alumno")
@Data
@NoArgsConstructor
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private int nia;

    @Column(length = 50, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String apellidos;

    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @Column(precision = 4, scale = 2, nullable = false, name = "nota_media_curso_anterior")
    private BigDecimal notaMediaCursoAnterior;

    @ManyToOne
    @JoinColumn(
            name = "id_curso",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_ALUMNO_CURSO"))
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Curso curso;


    public Alumno(int nia, String nombre, String apellidos, String email, double notaMediaCursoAnterior, Curso curso) {
        this.nia = nia;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.notaMediaCursoAnterior = BigDecimal.valueOf(notaMediaCursoAnterior);
        this.curso = curso;
    }
}
