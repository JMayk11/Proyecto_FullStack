package com.perfulandia.microservicio.proveedores.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    private String contactoEmail;

    @Column(nullable = false)
    private String marcaDistribuidora; // Ej: "Chanel", "Dior", "Paco Rabanne"

    // Constructor vacío (Obligatorio para JPA)
    public Proveedor() {}

    // Constructor con parámetros (Útil para crear instancias rápido en código y pruebas)
    public Proveedor(String nombre, String contactoEmail, String marcaDistribuidora) {
        this.nombre = nombre;
        this.contactoEmail = contactoEmail;
        this.marcaDistribuidora = marcaDistribuidora;
    }

    // Getters y Setters (Para que Spring pueda leer y modificar los atributos)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getContactoEmail() { return contactoEmail; }
    public void setContactoEmail(String contactoEmail) { this.contactoEmail = contactoEmail; }

    public String getMarcaDistribuidora() { return marcaDistribuidora; }
    public void setMarcaDistribuidora(String marcaDistribuidora) { this.marcaDistribuidora = marcaDistribuidora; }
}