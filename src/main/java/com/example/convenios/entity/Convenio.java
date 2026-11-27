
package com.example.convenios.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "convenios")
public class Convenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private String nombre;

    @Column(length = 1000)
    private String descripcion;

    @Column(length = 2000)
    private String condiciones;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "convenio_prestadores",
            joinColumns = @JoinColumn(name = "convenio_id")
    )
    @Column(name = "prestador")
    private List<String> prestadores = new ArrayList<>();

    public Convenio() {
    }

    public Convenio(
            String tipo,
            String nombre,
            String descripcion,
            String condiciones,
            List<String> prestadores
    ) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.condiciones = condiciones;
        this.prestadores = prestadores;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(String condiciones) {
        this.condiciones = condiciones;
    }

    public List<String> getPrestadores() {
        return prestadores;
    }

    public void setPrestadores(List<String> prestadores) {
        this.prestadores = prestadores;
    }
}
