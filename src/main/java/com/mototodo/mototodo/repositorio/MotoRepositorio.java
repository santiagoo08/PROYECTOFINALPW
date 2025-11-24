package com.mototodo.mototodo.repositorio;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mototodo.mototodo.entity.Motos;


@Repository
public interface MotoRepositorio extends JpaRepository<Motos, Long> {
	
	boolean existsByNombre(String nombre);
	Motos findByNombre(String nombre);

}
