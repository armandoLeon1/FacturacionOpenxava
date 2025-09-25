package com.tuempresa.facturacion_armando_leon.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Embeddable
public class DetalleFactura {

    @Column
    @Required
    private int cantidad;

    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    private Producto producto;

    @Column
    @Stereotype("DINERO")
    private double subtotal; // persistente en BD

    public DetalleFactura() {}

    // Mostrar subtotal en tiempo real en el formulario
    @Depends("cantidad, producto")
    @Stereotype("DINERO")
    @ReadOnly
    public double getSubtotalVisible() {
        if (producto == null) return 0;
        return cantidad * producto.getPrecio();
    }

    // Recalcular subtotal antes de guardar
    public void recalcularSubtotal() {
        if (producto != null) {
            this.subtotal = cantidad * producto.getPrecio();
        } else {
            this.subtotal = 0;
        }
    }

    // Getters y Setters
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
}
