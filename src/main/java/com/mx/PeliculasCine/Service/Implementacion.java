package com.mx.PeliculasCine.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.PeliculasCine.Dao.PeliculasDao;
import com.mx.PeliculasCine.Dominio.Peliculas;

@Service
public class Implementacion implements Metodos {

	// Intaciar clase
	@Autowired
	PeliculasDao peliculaDao;

	// Guardar
	@Override
	public void guardar(Peliculas pelicula) {
		peliculaDao.save(pelicula);
		System.out.println("Se guardo la pelicula.");

	}

	// Buscar
	@Override
	public Peliculas buscar(Peliculas pelicula) {

		return peliculaDao.findById(pelicula.getId()).orElse(null);
	}

	// Editar
	@Override
	public void editar(Peliculas pelicula) {
		peliculaDao.save(pelicula);
		System.out.println("Se edito la pelicula.");
	}

	// Eliminar
	@Override
	public void eliminar(Peliculas pelicula) {
		peliculaDao.delete(pelicula);
		System.out.println("Se guardo la pelicula.");

	}

	// (Listar)
	@Override
	public List<Peliculas> listar() {
		return (List<Peliculas>) peliculaDao.findAll();
	}

}
