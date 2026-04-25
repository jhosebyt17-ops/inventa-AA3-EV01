package com.inventa.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Clase Producto
 * Entidad JPA que representa la tabla productos en la base de datos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private int idProducto;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 0, message = "El precio no puede ser negativo")
    @Column(name = "precio", nullable = false)
    private double precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(name = "stock", nullable = false)
    private int stock;

    @Column(name = "categoria", length = 80)
    private String categoria;

    public Producto() {}

    public int getIdProducto()                  { return idProducto; }
    public void setIdProducto(int idProducto)   { this.idProducto = idProducto; }
    public String getNombre()                   { return nombre; }
    public void setNombre(String nombre)        { this.nombre = nombre; }
    public String getDescripcion()              { return descripcion; }
    public void setDescripcion(String desc)     { this.descripcion = desc; }
    public double getPrecio()                   { return precio; }
    public void setPrecio(double precio)        { this.precio = precio; }
    public int getStock()                       { return stock; }
    public void setStock(int stock)             { this.stock = stock; }
    public String getCategoria()                { return categoria; }
    public void setCategoria(String categoria)  { this.categoria = categoria; }
}
