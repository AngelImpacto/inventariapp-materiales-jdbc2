package com.inventariapp.materiales.vista;

import com.inventariapp.materiales.conexion.ConexionBD;
import com.inventariapp.materiales.dao.MaterialDAO;
import com.inventariapp.materiales.dao.MaterialDAOImpl;
import com.inventariapp.materiales.modelo.Material;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal del módulo de codificación de Materiales.
 * Presenta un menú de consola para probar las operaciones CRUD
 * (insertar, consultar, actualizar, eliminar) mediante JDBC.
 *
 * Estándar de nombramiento aplicado:
 *  - Clase en PascalCase.
 *  - Variables locales en camelCase.
 *
 * @author Luis Angel
 */
public class MenuPrincipal {

    private static final MaterialDAO materialDAO = new MaterialDAOImpl();
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1 -> insertarMaterial();
                case 2 -> consultarTodosMateriales();
                case 3 -> consultarMaterialPorId();
                case 4 -> actualizarMaterial();
                case 5 -> eliminarMaterial();
                case 0 -> System.out.println("Cerrando módulo de Materiales...");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcion != 0);

        ConexionBD.cerrarConexion();
        entrada.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MÓDULO DE MATERIALES - InventariApp (Recocraft) =====");
        System.out.println("1. Insertar material");
        System.out.println("2. Consultar todos los materiales");
        System.out.println("3. Consultar material por ID");
        System.out.println("4. Actualizar material");
        System.out.println("5. Eliminar material");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opción: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void insertarMaterial() {
        System.out.println("\n-- Insertar nuevo material --");
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.print("Tipo de material: ");
        String tipoMaterial = entrada.nextLine();
        System.out.print("Unidad de medida: ");
        String unidadMedida = entrada.nextLine();
        System.out.print("Cantidad disponible: ");
        BigDecimal cantidad = new BigDecimal(entrada.nextLine().trim());
        System.out.print("ID proveedor: ");
        int idProveedor = Integer.parseInt(entrada.nextLine().trim());

        Material material = new Material(nombre, tipoMaterial, unidadMedida, cantidad, idProveedor, "activo");
        boolean exito = materialDAO.insertar(material);

        System.out.println(exito ? "Material insertado correctamente." : "No se pudo insertar el material.");
    }

    private static void consultarTodosMateriales() {
        System.out.println("\n-- Listado de materiales --");
        List<Material> materiales = materialDAO.consultarTodos();

        if (materiales.isEmpty()) {
            System.out.println("No hay materiales registrados.");
            return;
        }
        for (Material material : materiales) {
            System.out.println(material);
        }
    }

    private static void consultarMaterialPorId() {
        System.out.print("\nID del material a consultar: ");
        int idMaterial = Integer.parseInt(entrada.nextLine().trim());
        Material material = materialDAO.consultarPorId(idMaterial);

        System.out.println(material != null ? material : "No se encontró el material con ID " + idMaterial);
    }

    private static void actualizarMaterial() {
        System.out.print("\nID del material a actualizar: ");
        int idMaterial = Integer.parseInt(entrada.nextLine().trim());
        Material material = materialDAO.consultarPorId(idMaterial);

        if (material == null) {
            System.out.println("No se encontró el material con ID " + idMaterial);
            return;
        }

        System.out.print("Nueva cantidad disponible (" + material.getCantidadDisponible() + "): ");
        BigDecimal nuevaCantidad = new BigDecimal(entrada.nextLine().trim());
        material.setCantidadDisponible(nuevaCantidad);

        System.out.print("Nuevo estado (activo/inactivo) (" + material.getEstado() + "): ");
        String nuevoEstado = entrada.nextLine().trim();
        material.setEstado(nuevoEstado);

        boolean exito = materialDAO.actualizar(material);
        System.out.println(exito ? "Material actualizado correctamente." : "No se pudo actualizar el material.");
    }

    private static void eliminarMaterial() {
        System.out.print("\nID del material a eliminar: ");
        int idMaterial = Integer.parseInt(entrada.nextLine().trim());
        boolean exito = materialDAO.eliminar(idMaterial);

        System.out.println(exito ? "Material eliminado correctamente." : "No se pudo eliminar el material.");
    }
}
