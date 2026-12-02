package com.davaticam.practica7.model;

import com.davaticam.practica7.enumModel.Turno;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

@Entity
@Table(name= "curso")
@Data
@NoArgsConstructor
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50, nullable = false)
    private String nombre;

    @Column(length = 50, nullable = false)
    private String ciclo;

    @Column(length = 50, nullable = false)
    private String aula;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private Turno turno;

    @OneToMany(mappedBy = "curso")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Alumno> alumnos = new ArrayList<>();

    @ManyToMany()
    @JoinTable(
            name = "curso_modulo",
            joinColumns = @JoinColumn(
                    name = "id_curso",
                    foreignKey = @ForeignKey(name = "FK_CURSOS")
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "id_modulo",
                    foreignKey = @ForeignKey(name = "FK_MODULOS")
            )
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Modulo> modulos = new ArrayList<>();


    public void addAlumno(Alumno alumno){
        if(alumno != null && !this.alumnos.contains(alumno)){
            this.alumnos.add(alumno);
            alumno.setCurso(this);
        }
    }

    public void removeAlumno(Alumno alumno){
        if(alumno != null && this.alumnos.remove(alumno)){
            if(alumno.getCurso() == this) alumno.setCurso(null);
        }
    }

    public String showAlumnos(){
        StringJoiner joiner = new StringJoiner(",", "[","]");
        for(Alumno alumno : this.alumnos){
            joiner.add(alumno.getNombre() + " " + alumno.getApellidos());
        }
        return this.nombre + " tiene un total de " + this.alumnos.size() + " alumnos: " + joiner;
    }

    public void addModulo(Modulo modulo){
        if(modulo != null && !this.modulos.contains(modulo)){
            this.modulos.add(modulo);
            modulo.getCursos().add(this);
        }
    }

    public void removeModulo(Modulo modulo){
        if(modulo != null && this.modulos.remove(modulo)){
            modulo.getCursos().remove(this);
        }
    }

    public String showModulos(){
        StringJoiner joiner = new StringJoiner(",", "[","]");
        for(Modulo modulo : this.modulos){
            joiner.add(modulo.getNombre() + " " + modulo.getCodigo());
        }
        return this.nombre + " tiene un total de " + this.modulos.size() + " modulos: " + joiner;
    }

    public Curso(String nombre, String ciclo, String aula, Turno turno) {
        this.nombre = nombre;
        this.ciclo = ciclo;
        this.aula = aula;
        this.turno = turno;
    }
}
