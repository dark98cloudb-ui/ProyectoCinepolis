package com.mx.ApiRestCinepolis.model;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CINEPOLIS")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Cinepolis {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PELI", columnDefinition = "INT", nullable = false)
	private Integer idPeli;
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHAR2(90)", nullable = false)
	private String nombre;
	
	@Column(name = "GENERO", columnDefinition = "VARCHAR2(80)", nullable = false)
	private String genero;
	
	@Column(name = "PRECIO", columnDefinition = "FLOAT", nullable = false)
	private double precio;
	
	@Column(name = "FECHA_LANZAMIENTO",	 columnDefinition = "DATE", nullable = false)
	private LocalDate fechaLanzamiento;
}
