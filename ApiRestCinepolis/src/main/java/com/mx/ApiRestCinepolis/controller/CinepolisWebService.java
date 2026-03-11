package com.mx.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Cinepolis;
import com.mx.ApiRestCinepolis.service.CinepolisServImp;

@RestController
@RequestMapping(path = "api/v2")
@CrossOrigin
public class CinepolisWebService {
	
	@Autowired
	CinepolisServImp cinepolisServImp;
	
	//http://localhost:9001/api/v2/mostrar
	@GetMapping(path = "mostrar")
	public List<Cinepolis> mostrarRegistros(){
		return cinepolisServImp.mostrar();
	}

}
