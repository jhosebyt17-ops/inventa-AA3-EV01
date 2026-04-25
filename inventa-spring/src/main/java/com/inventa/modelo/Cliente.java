package com.inventa.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Clase Cliente
 * Entidad JPA que representa la tabla clientes en la base de datos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private int idCliente;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @NotBlank(message = "El documento es obligatorio")
    @Column(name = "documento", nullable = false, unique = true, length = 20)
    private String documento;

    @Column(name = "correo", length = 150)
    private String correo;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "direccion", length = 200)
    private String direccion;

    public Cliente() {}

    public int getIdCliente()                  { return idCliente; }
    public void setIdCliente(int idCliente)    { this.idCliente = idCliente; }
    public String getNombre()                  { return nombre; }
    public void setNombre(String nombre)       { this.nombre = nombre; }
    public String getApellido()                { return apellido; }
    public void setApellido(String apellido)   { this.apellido = apellido; }
    public String getDocumento()               { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getCorreo()                  { return correo; }
    public void setCorreo(String correo)       { this.correo = correo; }
    public String getTelefono()                { return telefono; }
    public void setTelefono(String telefono)   { this.telefono = telefono; }
    public String getDireccion()               { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
