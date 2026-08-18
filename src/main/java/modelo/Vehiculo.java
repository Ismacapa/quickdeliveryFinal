/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public abstract class Vehiculo {

    protected String placa;
    protected String modelo;
    protected String estado;
    protected double capacidad;
    protected String conductorAsignado;

    public Vehiculo() {
        this.placa = "";
        this.modelo = "";
        this.estado = EstadoVehiculo.DISPONIBLE;
        this.capacidad = 0;
        this.conductorAsignado = "";
    }

    public Vehiculo(String placa, String modelo, double capacidad,
            String conductorAsignado) {
        this.placa = placa;
        this.modelo = modelo;
        this.estado = EstadoVehiculo.DISPONIBLE;
        this.capacidad = capacidad;
        this.conductorAsignado = conductorAsignado;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(double capacidad) {
        this.capacidad = capacidad;
    }

    public String getConductorAsignado() {
        return conductorAsignado;
    }

    public void setConductorAsignado(String conductorAsignado) {
        this.conductorAsignado = conductorAsignado;
    }

    public boolean enRuta() {
        return EstadoVehiculo.EN_RUTA.equalsIgnoreCase(estado);
    }
    public abstract double capacidadMaxima();

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Vehiculo{" + "placa=" + placa + ", modelo=" + modelo
                + ", estado=" + estado + ", capacidad=" + capacidad
                + ", conductorAsignado=" + conductorAsignado + '}';
    }

}
