package com.inventariapp.materiales.dao;

import com.inventariapp.materiales.conexion.ConexionBD;
import com.inventariapp.materiales.modelo.Material;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de MaterialDAO utilizando JDBC puro con PreparedStatement,
 * lo que garantiza parametrización segura de las consultas (previene
 * inyección SQL) sobre la tabla materiales de InventariApp.
 *
 * @author Luis Angel
 */
public class MaterialDAOImpl implements MaterialDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO materiales (nombre, tipo_material, unidad_medida, cantidad_disponible, id_proveedor, estado) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_CONSULTAR_POR_ID =
            "SELECT * FROM materiales WHERE id_material = ?";

    private static final String SQL_CONSULTAR_TODOS =
            "SELECT * FROM materiales ORDER BY id_material";

    private static final String SQL_ACTUALIZAR =
            "UPDATE materiales SET nombre = ?, tipo_material = ?, unidad_medida = ?, " +
            "cantidad_disponible = ?, id_proveedor = ?, estado = ? WHERE id_material = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM materiales WHERE id_material = ?";

    @Override
    public boolean insertar(Material material) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR)) {

            sentencia.setString(1, material.getNombre());
            sentencia.setString(2, material.getTipoMaterial());
            sentencia.setString(3, material.getUnidadMedida());
            sentencia.setBigDecimal(4, material.getCantidadDisponible());
            sentencia.setObject(5, material.getIdProveedor());
            sentencia.setString(6, material.getEstado());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar material: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Material consultarPorId(int idMaterial) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_POR_ID)) {

            sentencia.setInt(1, idMaterial);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearMaterial(resultado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar material por id: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Material> consultarTodos() {
        List<Material> materiales = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_TODOS);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                materiales.add(mapearMaterial(resultado));
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar materiales: " + e.getMessage());
        }
        return materiales;
    }

    @Override
    public boolean actualizar(Material material) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            sentencia.setString(1, material.getNombre());
            sentencia.setString(2, material.getTipoMaterial());
            sentencia.setString(3, material.getUnidadMedida());
            sentencia.setBigDecimal(4, material.getCantidadDisponible());
            sentencia.setObject(5, material.getIdProveedor());
            sentencia.setString(6, material.getEstado());
            sentencia.setInt(7, material.getIdMaterial());

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar material: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int idMaterial) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setInt(1, idMaterial);

            int filasAfectadas = sentencia.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar material: " + e.getMessage());
            return false;
        }
    }

    /**
     * Convierte una fila del ResultSet en un objeto Material.
     * Método privado de apoyo (helper) en camelCase.
     */
    private Material mapearMaterial(ResultSet resultado) throws SQLException {
        Material material = new Material();
        material.setIdMaterial(resultado.getInt("id_material"));
        material.setNombre(resultado.getString("nombre"));
        material.setTipoMaterial(resultado.getString("tipo_material"));
        material.setUnidadMedida(resultado.getString("unidad_medida"));
        material.setCantidadDisponible(resultado.getBigDecimal("cantidad_disponible"));
        material.setIdProveedor((Integer) resultado.getObject("id_proveedor"));
        material.setEstado(resultado.getString("estado"));
        if (resultado.getTimestamp("fecha_registro") != null) {
            material.setFechaRegistro(resultado.getTimestamp("fecha_registro").toLocalDateTime());
        }
        return material;
    }
}
