package com.mx.ApiRestCinepolis.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestCinepolis.model.Cinepolis;


public interface CinepolisDao extends JpaRepository<Cinepolis, Integer>{

}
