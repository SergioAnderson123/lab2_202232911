package org.example.lab2_20223291.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name= "mascota")
public class mascota {

    // entidad correspondiente a la tabla de mascotas utilizando JPA.

    @Id
    @Column(name = "id" , nullable = false , length = 5)
    private int id;

    @Column(name = "nombre" , nullable = false , length = 40)
    private String nombre;

    @Column(name = "especie" , nullable = false , length = 30)
    private String especie;

    @Column(name = "raza" , nullable = false , length =  30)
    private String raza;

    @Column(name= "edad" , nullable = false , length = 15 )
    private int edad;

    @Column(name = "nombre_dueno" , nullable = false , length = 40)
    private String nombreDueno;

    @Column(name = "telefono" , nullable = false , length = 24)
    private String telefono;

    @Column(name = "estado" , nullable = false , length = 5 )
    private int estado;



}
