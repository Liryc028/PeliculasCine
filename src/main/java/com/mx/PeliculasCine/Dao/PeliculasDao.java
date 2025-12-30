package com.mx.PeliculasCine.Dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.PeliculasCine.Dominio.Peliculas;

@Repository
public interface PeliculasDao extends CrudRepository<Peliculas, Integer>{

}
