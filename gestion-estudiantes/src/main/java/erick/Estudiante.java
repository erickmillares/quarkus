package erick;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

@Entity
public class Estudiante extends PanacheEntity {
    @Column(nullable = false)
    public String nombres;
    @Column(nullable = false)
    public String apellidos;
    @Column(nullable = false)
    public String ci;
    @Column(nullable = false)
    public String correo;
    @Column(nullable = false)
    public String carrera;
    @Column(nullable = false)
    public String semestre;
}
