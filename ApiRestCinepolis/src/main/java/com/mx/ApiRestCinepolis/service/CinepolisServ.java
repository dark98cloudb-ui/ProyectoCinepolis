package com.mx.ApiRestCinepolis.service;

import java.util.List;

import com.mx.ApiRestCinepolis.model.Cinepolis;


public interface CinepolisServ {
	public List<Cinepolis> mostrar();
	
	public boolean guardar(Cinepolis cinepoli);
	
	public Cinepolis buscar(Integer idPeli);
	
	public boolean editar(Cinepolis cinepoli);
	
	public boolean eliminar(Integer idPeli);
	

}
