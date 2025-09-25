package com.tuempresa.facturacion_armando_leon.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Categoria {
	 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
    private Integer id_categoria;

    @Column(length = 100)
    @Required
    private String descripcion;
    
    public Categoria() {}

	/**
	 * @return the id_categoria
	 */
	public Integer getId_categoria() {
		return id_categoria;
	}

	/**
	 * @param id_categoria the id_categoria to set
	 */
	public void setId_categoria(Integer id_categoria) {
		this.id_categoria = id_categoria;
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
    
    

}
