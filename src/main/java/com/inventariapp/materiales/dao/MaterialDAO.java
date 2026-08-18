package com.inventariapp.materiales.dao;

import com.inventariapp.materiales.modelo.Material;
import java.util.List;

/**
 * Contrato DAO (Data Access Object) para la entidad Material.
 * Define las operaciones CRUD que debe implementar cualquier
 * clase de acceso a datos para esta entidad.
 *
 * Estándar de nombramiento aplicado:
 *  - Interfaz en PascalCase, sufijo DAO.
 *  - Métodos en camelCase con verbo que indica la acción
 *    (insertar, consultar, actualizar, eliminar).
 *
 * @author Luis Angel
 */
public interface MaterialDAO {

    /** Inserta un nuevo material en la base de datos. */
    boolean insertar(Material material);

    /** Consulta un material por su identificador. */
    Material consultarPorId(int idMaterial);

    /** Consulta todos los materiales registrados. */
    List<Material> consultarTodos();

    /** Actualiza los datos de un material existente. */
    boolean actualizar(Material material);

    /** Elimina un material por su identificador. */
    boolean eliminar(int idMaterial);
}
