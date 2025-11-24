package com.mototodo.mototodo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para gestionar las operaciones CRUD de la entidad {@link Bancos}.
 * Extiende JpaRepository para acceder a métodos como save, findAll, findById, delete, etc.
 */
import org.springframework.stereotype.Repository;

import com.mototodo.mototodo.entity.Bancos;
@Repository
public interface BancoRepo extends JpaRepository<Bancos, Long>{

}
