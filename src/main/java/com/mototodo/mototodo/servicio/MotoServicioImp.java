package com.mototodo.mototodo.servicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.repositorio.MotoRepositorio;

/**
 * Implementación del servicio {@link MotoServicio} para gestionar operaciones
 * relacionadas con motos dentro del sistema MotoTodo.
 *
 * <p>Esta clase maneja las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * sobre las motos y se encarga del almacenamiento físico de las imágenes
 * asociadas a cada moto en el servidor.</p>
 *
 * <p>Se utiliza {@link MotoRepositorio} para interactuar con la base de datos.</p>
 */
@Service
public class MotoServicioImp implements MotoServicio {

    @Autowired
    private MotoRepositorio motoRepositorio;

    /** Directorio local donde se guardan las imágenes de las motos */
    private static final String UPLOAD_DIR = "src/main/resources/static/img/";

    /**
     * Lista todas las motos registradas en el sistema.
     *
     * @return lista de objetos {@link Motos}
     */
    @Override
    public List<Motos> listarMotos() {
        return motoRepositorio.findAll();
    }

    /**
     * Obtiene una moto según su ID.
     *
     * @param id identificador único de la moto
     * @return objeto {@link Motos} correspondiente al ID proporcionado,
     *         o {@code null} si no se encuentra
     */
    @Override
    public Motos obtenerMotosid(Long id) {
        return motoRepositorio.findById(id).orElse(null);
    }

    /**
     * Guarda una moto nueva o actualiza una existente.
     * <p>Si se proporciona una imagen, la almacena en el servidor
     * y genera un nombre único basado en un timestamp.</p>
     *
     * <p>Valida que no existan duplicados por nombre de moto.</p>
     *
     * @param moto   objeto {@link Motos} con los datos de la moto
     * @param imagen archivo de imagen asociado a la moto
     * @return la moto guardada o actualizada
     * @throws IllegalArgumentException si ya existe una moto con el mismo nombre
     * @throws RuntimeException si ocurre un error al subir la imagen
     */
    @Override
    public Motos guardar(Motos moto, MultipartFile imagen) {
        // Validación de duplicado para motos nuevas
        if (moto.getId() == null && motoRepositorio.existsByNombre(moto.getNombre())) {
            throw new IllegalArgumentException("Ya existe una moto con ese nombre");
        }

        // Validación de duplicado para motos existentes
        if (moto.getId() != null) {
            Motos otra = motoRepositorio.findByNombre(moto.getNombre());
            if (otra != null && !otra.getId().equals(moto.getId())) {
                throw new IllegalArgumentException("Ya existe otra moto con ese nombre");
            }
        }

        try {
            if (!imagen.isEmpty()) {
                // Generar nombre único para la imagen
                String nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();
                Path ruta = Paths.get(UPLOAD_DIR + nombreArchivo);
                Files.write(ruta, imagen.getBytes());

                // URL que se puede usar en el frontend
                moto.setImagen_url("/img/" + nombreArchivo);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al subir imagen", e);
        }

        return motoRepositorio.save(moto);
    }

    /**
     * Elimina una moto y su imagen asociada del servidor.
     *
     * @param id identificador de la moto a eliminar
     */
    @Override
    public void eliminar(Long id) {
        Motos moto = obtenerMotosid(id);
        eliminarImagen(moto.getImagen_url());
        motoRepositorio.deleteById(id);
    }

    /**
     * Elimina físicamente la imagen asociada a una moto del servidor.
     *
     * @param rutaImagen URL de la imagen a eliminar
     */
    private void eliminarImagen(String rutaImagen) {
        if (rutaImagen != null && !rutaImagen.isEmpty()) {
            String nombreArchivo = rutaImagen.replace("/img/", "");
            Path ruta = Paths.get(UPLOAD_DIR + nombreArchivo);

            try {
                Files.deleteIfExists(ruta);
                System.out.println("Imagen eliminada: " + ruta.toString());
            } catch (IOException e) {
                System.out.println("No se pudo eliminar la imagen: " + ruta.toString());
            }
        }
    }
}
