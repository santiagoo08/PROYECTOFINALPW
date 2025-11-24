package com.mototodo.mototodo.repositorio;



import org.springframework.data.jpa.repository.JpaRepository;

import com.mototodo.mototodo.entity.Usuarios;



public interface UsuarioRepositorio extends JpaRepository<Usuarios, Long>{
	public Usuarios findByUserName(String userName);
	boolean existsByuserName(String userName);

	
}
