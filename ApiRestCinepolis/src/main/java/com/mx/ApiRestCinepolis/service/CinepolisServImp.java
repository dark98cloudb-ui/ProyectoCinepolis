package com.mx.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.dao.CinepolisDao;
import com.mx.ApiRestCinepolis.model.Cinepolis;



@Service
public class CinepolisServImp implements CinepolisServ{
	
	
	@Autowired
	CinepolisDao cinepolisDao;
	
	@Transactional(readOnly = true)
	@Override
	public List<Cinepolis> mostrar() {
		// TODO Auto-generated method stub
		
		List<Cinepolis> registroTabla = cinepolisDao.findAll();
		return registroTabla;
		
	}

	@Override
	public boolean guardar(Cinepolis cinepoli) {
		// TODO Auto-generated method stub
		
		boolean existe = false;
		
		for(Cinepolis p : mostrar()) {

	        if(p.getNombre().equalsIgnoreCase(cinepoli.getNombre()) && p.getGenero().equalsIgnoreCase(cinepoli.getGenero())) {

	            existe = true;
	            break;
	        }
	    }

	    if(!existe){
	        cinepolisDao.save(cinepoli);
	    }

	    return existe;
	}
	@Transactional
	@Override
	public Cinepolis buscar(Integer idPeli) {
		// TODO Auto-generated method stub
		Cinepolis pelicula = cinepolisDao.findById(idPeli).orElse(null);
	    return pelicula;
	}

	@Override
	public boolean editar(Cinepolis cinepoli) {
		// TODO Auto-generated method stub
		if(buscar(cinepoli.getIdPeli()) != null){

	        cinepolisDao.save(cinepoli);
	        return true;

	    }else
	        return false;
	    
	}

	@Override
	public boolean eliminar(Integer idPeli) {
		// TODO Auto-generated method stub
		if(buscar(idPeli) != null){

	        cinepolisDao.deleteById(idPeli);
	        return true;

	    }else
	        return false;
	    }
	
}
