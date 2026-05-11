package org.cuatrovientos.ed;

public class Producto {
	private String nombre;
	private float precio;
	private int cantidad;
	
	public Producto(String nombre, float precio, int cantidad) {
		this.nombre = nombre;
		this.precio = precio;
		this.cantidad = cantidad;
	}
	
	public float precioTotal() {
		
		return this.precio*this.cantidad;
		
	}

	@Override
	public String toString() {
		return "Producto [nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad + "]";
	}

	public String getName() {
		return this.nombre;
	}

	public float getPrecio() {
		return this.precio;
	}

	public int getCantidad() {
		return this.cantidad;
	}
	
	
	
}
