package com.inventa.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Venta
 * Entidad JPA que representa la tabla ventas en la base de datos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private int idVenta;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @Column(name = "fecha_venta")
    private LocalDateTime fechaVenta;

    @Column(name = "total", nullable = false)
    private double total;

    @Column(name = "estado", length = 30)
    private String estado;

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<DetalleVenta> detalles = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.fechaVenta = LocalDateTime.now();
        if (this.estado == null) this.estado = "ACTIVA";
    }

    public Venta() {}

    public int getIdVenta()                        { return idVenta; }
    public void setIdVenta(int idVenta)            { this.idVenta = idVenta; }
    public Cliente getCliente()                    { return cliente; }
    public void setCliente(Cliente cliente)        { this.cliente = cliente; }
    public LocalDateTime getFechaVenta()           { return fechaVenta; }
    public void setFechaVenta(LocalDateTime f)     { this.fechaVenta = f; }
    public double getTotal()                       { return total; }
    public void setTotal(double total)             { this.total = total; }
    public String getEstado()                      { return estado; }
    public void setEstado(String estado)           { this.estado = estado; }
    public List<DetalleVenta> getDetalles()        { return detalles; }
    public void setDetalles(List<DetalleVenta> d)  { this.detalles = d; }
}
