package com.tuempresa.facturacion_armando_leon.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Hidden
    private Integer id; 

    @Column(length = 20, unique = true)
    @Required
    private String cedula;

    @Column(length = 30)
    @Required
    private String nombre;

    @Column(length = 30)
    @Required
    private String apellido;

    @Column(length = 20)
    @Required
    private String telefono;
    
    @ManyToOne
    @DescriptionsList(descriptionProperties = "descripcion")
    private Direccion direccion;

    public Cliente() {
    }



    /**
	 * @return the direccion
	 */
	public Direccion getDireccion() {
		return direccion;
	}



	/**
	 * @param direccion the direccion to set
	 */
	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
	}



	public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}

