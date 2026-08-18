/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Katia
 */
public class Incidencia {

    private String codigo;
    private Paquete paquete;
    private String tipoIncidencia;
    private String descripcion;
    private String evidencia;
    private Date fecha;

    public Incidencia() {
        this.codigo = "";
        this.paquete = null;
        this.tipoIncidencia = "";
        this.descripcion = "";
        this.evidencia = "";
        this.fecha = new Date();
    }

    public Incidencia(String codigo, Paquete paquete, String tipoIncidencia,
            String descripcion, String evidencia) {
        this.codigo = codigo;
        this.paquete = paquete;
        this.tipoIncidencia = tipoIncidencia;
        this.descripcion = descripcion;
        this.evidencia = evidencia;
        this.fecha = new Date();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Paquete getPaquete() {
        return paquete;
    }

    public void setPaquete(Paquete paquete) {
        this.paquete = paquete;
    }

    public String getTipoIncidencia() {
        return tipoIncidencia;
    }

    public void setTipoIncidencia(String tipoIncidencia) {
        this.tipoIncidencia = tipoIncidencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEvidencia() {
        return evidencia;
    }

    public void setEvidencia(String evidencia) {
        this.evidencia = evidencia;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getCodigoPaquete() {
        if (paquete == null) {
            return "Sin paquete";
        }
        return paquete.getCodigo();
    }

    @Override
    public String toString() {
        return "Incidencia{" + "codigo=" + codigo + ", paquete=" + getCodigoPaquete()
                + ", tipo=" + tipoIncidencia + ", descripcion=" + descripcion
                + ", fecha=" + fecha + '}';
    }

}