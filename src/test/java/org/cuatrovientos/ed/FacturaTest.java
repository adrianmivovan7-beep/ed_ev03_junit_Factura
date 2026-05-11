package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacturaTest {
	Factura f;
	@BeforeEach
	void setUp() throws Exception {
		f = new Factura();
	}

	@Test
	void testTotalFactura() {
		Producto p1 = new Producto("pan",0.50f, 1);
		Producto p2 = new Producto("pan", 1f, 5);
		float totalExpected = (1f*5) + 0.50f;
		f.meterProducto(p1);
		f.meterProducto(p2);
		assertEquals(totalExpected, f.totalFactura());
	}
	
	@Test
	void testAplicarIva() {
		Producto p1 = new Producto("pan",0.50f, 1);
		Producto p2 = new Producto("pan", 1f, 5);
		float totalExpected = ((1f*5) + 0.50f)*1.21f;
		f.meterProducto(p1);
		f.meterProducto(p2);
		assertEquals(totalExpected, f.aplicarIva(21f));
	}
}
