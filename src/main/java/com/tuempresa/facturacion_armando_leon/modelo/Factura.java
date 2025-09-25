package com.tuempresa.facturacion_armando_leon.modelo;

import java.time.*;
import java.util.*;

import javax.persistence.*;

import org.openxava.annotations.*;


@View(members=
"numero, fecha, cliente;" + 
"detalles;"                  // tabla de detalles
)

@Entity
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
    private Integer id_factura;

    @Column(length=30, unique=true)
    @Required
    private String numero;

    @Column
    @Required
    @Stereotype("FECHA")
    private LocalDate fecha;

    @ManyToOne
    @Required
    @DescriptionsList(descriptionProperties="nombre, apellido")
    private Cliente cliente;

    // Total persistente en BD
    @Column
    @Stereotype("DINERO")
    private double total;

    @ElementCollection
    @ListProperties("producto.codigo, producto.descripcion, producto.precio, cantidad, subtotalVisible")
    private List<DetalleFactura> detalles;
    

    public Factura() {}

    // Recalcular subtotal de cada detalle y total antes de guardar
    @PrePersist
    @PreUpdate
    public void recalcularTotales() {
        if (detalles != null) {
            for (DetalleFactura d : detalles) {
                d.recalcularSubtotal(); // recalcula y guarda subtotal
            }
            this.total = detalles.stream()
                                 .mapToDouble(DetalleFactura::getSubtotal)
                                 .sum(); // guarda total en BD
        } else {
            this.total = 0;
        }
    }

    // Getters y Setters
    public Integer getId_factura() { return id_factura; }
    public void setId_factura(Integer id_factura) { this.id_factura = id_factura; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<DetalleFactura> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleFactura> detalles) { this.detalles = detalles; }
}
