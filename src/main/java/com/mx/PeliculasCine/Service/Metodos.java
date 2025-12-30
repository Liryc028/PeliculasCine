package com.mx.PeliculasCine.Service;

import java.util.List;

import com.mx.PeliculasCine.Dominio.Peliculas;

public interface Metodos {
	// CRUD basico

	// Guardar
	void guardar(Peliculas pelicula);

	// Buscar
	Peliculas buscar(Peliculas pelicula);

	// Editar
	void editar(Peliculas pelicula);

	// Eliminar
	void eliminar(Peliculas pelicula);

	// (Listar)
	List<Peliculas> listar();

}
