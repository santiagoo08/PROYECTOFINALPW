package com.mototodo.mototodo.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mototodo.mototodo.entity.Bancos;
import com.mototodo.mototodo.repositorio.BancoRepo;

/**
 * Implementación del servicio {@link BancoService} para manejar operaciones
 * relacionadas con los bancos dentro del sistema MotoTodo.
 *
 * <p>Esta clase utiliza {@link BancoRepo} para interactuar con la base de
 * datos y proveer métodos que permiten listar todos los bancos o buscar un
 * banco específico por su ID.</p>
 */
@Service
public class BancoServiceImp implements BancoService {

    @Autowired
    private BancoRepo bancoRepo;

    /**
     * Obtiene todos los bancos almacenados en la base de datos.
     *
     * @return lista de objetos {@link Bancos} que representan todos los bancos
     */
    @Override
    public List<Bancos> listar() {
        return bancoRepo.findAll();
    }

    /**
     * Busca un banco según su ID.
     *
     * @param id identificador único del banco a buscar
     * @return objeto {@link Bancos} correspondiente al ID proporcionado
     * @throws RuntimeException si no se encuentra ningún banco con el ID dado
     */
    @Override
    public Bancos obtenerPorId(Long id) {
        return bancoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Banco no encontrado"));
    }
}
