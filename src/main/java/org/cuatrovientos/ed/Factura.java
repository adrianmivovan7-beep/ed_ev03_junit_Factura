package org.cuatrovientos.ed;

import java.util.Vector;

public class Factura {
	public Vector<Producto> productos = new Vector<Producto>();
	
	public void meterProducto(Producto p) {
		productos.add(p);
	}
	
	public float totalFactura() {
		float total = 0f;
		for(Producto p: productos) {
			total += p.precioTotal();
		}
		return total;
	}
	
	public float aplicarIva(float iva) {
		float totalIva = totalFactura();
		return totalIva*(1 + iva/100);
	}
}
