package org.cuatrovientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductoTest {
	Producto p;
	@BeforeEach
	void setUp() throws Exception {
		p = new Producto("pan",0.50f, 1);
	}

	@Test
	void testNuevo() {
		 assertEquals(p.getName(), "pan");
		 assertEquals(p.getPrecio(), 0.50f);
		 assertEquals(p.getCantidad(), 1);
	}
	
	@Test
	void testPrecioTotal() {
		assertEquals(p.precioTotal(), 0.50f);
	}

}
