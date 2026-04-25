package com.inventa.modelo;

import jakarta.persistence.*;

/**
 * Clase DetalleVenta
 * Entidad JPA que representa la tabla detalle_venta en la base de datos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Entity
@Table(name = "detalle_venta")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private int idDetalle;

    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false)
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "precio_unitario", nullable = false)
    private double precioUnitario;

    @Column(name = "subtotal", nullable = false)
    private double subtotal;

    public DetalleVenta() {}

    public int getIdDetalle()                       { return idDetalle; }
    public void setIdDetalle(int idDetalle)         { this.idDetalle = idDetalle; }
    public Venta getVenta()                         { return venta; }
    public void setVenta(Venta venta)               { this.venta = venta; }
    public Producto getProducto()                   { return producto; }
    public void setProducto(Producto producto)      { this.producto = producto; }
    public int getCantidad()                        { return cantidad; }
    public void setCantidad(int cantidad)           { this.cantidad = cantidad; }
    public double getPrecioUnitario()               { return precioUnitario; }
    public void setPrecioUnitario(double p)         { this.precioUnitario = p; }
    public double getSubtotal()                     { return subtotal; }
    public void setSubtotal(double subtotal)        { this.subtotal = subtotal; }
}
