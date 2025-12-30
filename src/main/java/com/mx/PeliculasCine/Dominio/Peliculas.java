package com.mx.PeliculasCine.Dominio;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "PELICULAS_2025")
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Getter
@Setter
public class Peliculas {

	// Atributos
	@Id
	int id;
	String nombre;
	String genero;
	String director;
	String pais;
	Double precio;
	@Column(name = "ANIO_ESTRENO", columnDefinition = "DATE")
	Date anioEstreno;

}
