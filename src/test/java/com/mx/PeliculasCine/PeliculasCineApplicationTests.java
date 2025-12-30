package com.mx.PeliculasCine;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mx.PeliculasCine.Dominio.Peliculas;
import com.mx.PeliculasCine.Service.Implementacion;

@SpringBootTest
class PeliculasCineApplicationTests {

	@Autowired
	Implementacion impl;

	Peliculas pelicula = new Peliculas();

	// Guardar
//	@Test
//	@Order(1)
//	public void guardar() {
//		pelicula.setId(1);
//		pelicula.setNombre("PELICULA1");
//		pelicula.setGenero("TERROR");
//		pelicula.setDirector("DIRECTOR");
//		pelicula.setPais("PAIS1");
//		pelicula.setPrecio(200.0);
//		pelicula.setAnioEstreno(new Date(2004, 01, 02));
//		impl.guardar(pelicula);
//
//	}

	// Buscar
	@Test
	@Order(2)
	public void buscarId() {
		pelicula.setId(1);
		Peliculas peliBuscar = impl.buscar(pelicula);
		System.out.println("Se encontro la palicula: " + peliBuscar);
	}

	// Editar
	@Test
	@Order(3)
	public void editar() {
		pelicula.setId(1);
		Peliculas peliEditar = impl.buscar(pelicula);
		System.out.println("Se editara la palicula: " + peliEditar);

		peliEditar.setGenero("Chistosa");
		impl.editar(peliEditar);
		System.out.println("Se edito la pelicula: " + peliEditar);
	}

	// Listar
	@Test
	@Order(4)
	public void listar() {
		List<Peliculas> lista = impl.listar();
		System.out.println("La lista contiene: " + lista);
		assertFalse(lista.isEmpty(), "Lista vacia");
	}

	// Elimnar
//	@Test
//	@Order(5)
//	public void eliminar() {
//		pelicula.setId(1);
//		impl.eliminar(pelicula);
//	}

}
