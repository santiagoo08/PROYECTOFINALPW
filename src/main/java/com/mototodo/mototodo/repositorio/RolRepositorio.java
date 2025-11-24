package com.mototodo.mototodo.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



import com.mototodo.mototodo.entity.Rol;



@Repository
public interface RolRepositorio extends JpaRepository<Rol, Long>{
 Optional<Rol> findByRolName( String rolName);
 
}
