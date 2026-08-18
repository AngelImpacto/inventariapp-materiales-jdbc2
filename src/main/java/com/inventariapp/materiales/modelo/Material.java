package com.inventariapp.materiales.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Clase modelo (POJO) que representa un material de materia prima
 * reciclada dentro del inventario de InventariApp - Recocraft.
 *
 * Estándar de nombramiento aplicado:
 *  - Clase en PascalCase (Material).
 *  - Atributos en camelCase.
 *  - Getters y setters siguiendo la convención JavaBeans.
 *
 * @author Luis Angel
 */
public class Material {

    private int idMaterial;
    private String nombre;
    private String tipoMaterial;
    private String unidadMedida;
    private BigDecimal cantidadDisponible;
    private Integer idProveedor;
    private String estado;
    private LocalDateTime fechaRegistro;

    public Material() {
    }

    public Material(String nombre, String tipoMaterial, String unidadMedida,
                     BigDecimal cantidadDisponible, Integer idProveedor, String estado) {
        this.nombre = nombre;
        this.tipoMaterial = tipoMaterial;
        this.unidadMedida = unidadMedida;
        this.cantidadDisponible = cantidadDisponible;
        this.idProveedor = idProveedor;
        this.estado = estado;
    }

    public Material(int idMaterial, String nombre, String tipoMaterial, String unidadMedida,
                     BigDecimal cantidadDisponible, Integer idProveedor, String estado,
                     LocalDateTime fechaRegistro) {
        this.idMaterial = idMaterial;
        this.nombre = nombre;
        this.tipoMaterial = tipoMaterial;
        this.unidadMedida = unidadMedida;
        this.cantidadDisponible = cantidadDisponible;
        this.idProveedor = idProveedor;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(int idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(String tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public BigDecimal getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(BigDecimal cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public Integer getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Integer idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Material{" +
                "idMaterial=" + idMaterial +
                ", nombre='" + nombre + '\'' +
                ", tipoMaterial='" + tipoMaterial + '\'' +
                ", unidadMedida='" + unidadMedida + '\'' +
                ", cantidadDisponible=" + cantidadDisponible +
                ", idProveedor=" + idProveedor +
                ", estado='" + estado + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}
