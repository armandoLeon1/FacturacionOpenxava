package com.tuempresa.facturacion_armando_leon.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Producto {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
	private Integer id_producto;
	
	@Column(length=40, unique=true)
	@Required
	private int codigo;
	
	@Column(length=40)
	@Required
	private String descripcion;
	
	@ManyToOne
	@DescriptionsList(descriptionProperties="descripcion")
	private Categoria categoria;
	
	@Column
	private double precio;
	
	public Producto() {}

	/**
	 * @return the id_producto
	 */
	public Integer getId_producto() {
		return id_producto;
	}

	/**
	 * @param id_producto the id_producto to set
	 */
	public void setId_producto(Integer id_producto) {
		this.id_producto = id_producto;
	}
	

	/**
	 * @return the codigo
	 */
	public int getCodigo() {
		return codigo;
	}

	/**
	 * @param codigo the codigo to set
	 */
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	/**
	 * @return the descripcion
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * @param descripcion the descripcion to set
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * @return the categoria
	 */
	public Categoria getCategoria() {
		return categoria;
	}

	/**
	 * @param categoria the categoria to set
	 */
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	/**
	 * @return the precio
	 */
	public double getPrecio() {
		return precio;
	}

	/**
	 * @param precio the precio to set
	 */
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
	
	
	
	

}
