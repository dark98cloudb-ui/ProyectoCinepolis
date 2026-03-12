package com.mx.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
	
	//http://localhost:9001/api/v2/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Cinepolis cinepoli){
	    try {

	        boolean respuesta = cinepolisServImp.guardar(cinepoli);

	        if(respuesta == true)
	            return new ResponseEntity<String>("No se guardó, la película ya existe", HttpStatus.OK);
	        else
	            return new ResponseEntity<Cinepolis>(cinepoli, HttpStatus.CREATED);

	    } catch (Exception e) {

	        return new ResponseEntity<String>("Error al registrar la película " + e.getMessage(), HttpStatus.OK);
	    }
	}
	//http://localhost:9001/api/v2/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Cinepolis cinepoli){

	    Cinepolis peliculaEncontrada = cinepolisServImp.buscar(cinepoli.getIdPeli());

	    if(peliculaEncontrada == null)
	        return new ResponseEntity<String>("No se encontró ese registro", HttpStatus.OK);
	    else
	        return new ResponseEntity<Cinepolis>(peliculaEncontrada, HttpStatus.OK);

	}
	
	//http://localhost:9001/api/v2/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Cinepolis cinepoli){

	    try {

	        boolean respuesta = cinepolisServImp.editar(cinepoli);

	        if(respuesta == false)
	            return new ResponseEntity<String>("No existe la película para actualizar", HttpStatus.OK);
	        else
	            return new ResponseEntity<Cinepolis>(cinepoli, HttpStatus.CREATED);

	    } catch (Exception e) {

	        return new ResponseEntity<String>("Error al actualizar la información " + e.getMessage(), HttpStatus.OK);
	    }

	}
	
	//http://localhost:9001/api/v2/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String> eliminar(@RequestBody Cinepolis cinepoli){

	    try {

	        boolean respuesta = cinepolisServImp.eliminar(cinepoli.getIdPeli());

	        if(respuesta == false)
	            return new ResponseEntity<String>("No existe el registro a eliminar", HttpStatus.OK);
	        else
	            return new ResponseEntity<String>("Película eliminada correctamente", HttpStatus.OK);

	    } catch (Exception e) {

	        return new ResponseEntity<String>("Error al eliminar " + e.getMessage(), HttpStatus.OK);
	    }

	}
}
