package com.davaticam.practica7.model;

import com.davaticam.practica7.enumModel.NivelCurso;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

@Entity
@Data
@Table(name = "modulo")
@NoArgsConstructor
public class Modulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50, nullable = false)
    private String nombre;

    @Column(length = 4, nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false, name = "horas_semanales")
    private int horasSemanales;

    @Column(nullable = false, name = "horas_totales")
    private int horasTotales;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false, name = "nivel_curso")
    private NivelCurso nivelCurso;

    @Column(nullable = false)
    private boolean optativo;

    @Column(nullable = false)
    private boolean activo;

    @ManyToMany(mappedBy = "modulos")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Curso> cursos = new ArrayList<>();

    public String showCursos(){
        StringJoiner joiner = new StringJoiner(",", "[", "]");
        for (Curso c : this.cursos){
            joiner.add(c.getNombre());
        }
        return this.nombre + " se imparte en " + this.cursos.size() + " cursos: " + joiner;
    }

    public Modulo(String nombre, String codigo, int horasSemanales, int horasTotales, NivelCurso nivelCurso, boolean optativo, boolean activo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.horasSemanales = horasSemanales;
        this.horasTotales = horasTotales;
        this.nivelCurso = nivelCurso;
        this.optativo = optativo;
        this.activo = activo;
    }
}
