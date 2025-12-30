package com.mx.PeliculasCine.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.PeliculasCine.Dominio.Peliculas;
import com.mx.PeliculasCine.Service.Implementacion;

@RestController
@RequestMapping(value = "Api/WebService")
@CrossOrigin("*")
public class PeliculasWS {

	@Autowired
	Implementacion impl;

	// Endpoint: guardar
	@PostMapping(value = "guardar")
	public void guardar(@RequestBody Peliculas pelicula) {
		impl.guardar(pelicula);

	}

	// Enpoint: buscar
	@PostMapping(value = "buscar")
	public Peliculas nuscar(@RequestBody Peliculas pelicula) {
		Peliculas peliBuscar = impl.buscar(pelicula);
		return peliBuscar;
	}

	// Endpoint: editar
	@PostMapping(value = "editar")
	public void editar(@RequestBody Peliculas pelicula) {
		impl.editar(pelicula);
	}

	// Enpoint: eliminar
	@PostMapping(value = "eliminar")
	public void eliminar(@RequestBody Peliculas pelicula) {
		impl.eliminar(pelicula);
	}

	// Enpoint: listar
	@GetMapping(value = "listar")
	public List<Peliculas> listar() {
		return impl.listar();
	}
}
