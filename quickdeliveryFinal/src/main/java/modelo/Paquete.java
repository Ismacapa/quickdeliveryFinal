/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public class Paquete {

    private int idPaquete;
    private String codigo;
    private Cliente cliente;
    private String destino;
    private double peso;
    private String estado;
    private Vehiculo vehiculoAsignado;

    public Paquete() {
        this.idPaquete = 0;
        this.codigo = "";
        this.cliente = null;
        this.destino = "";
        this.peso = 0;
        this.estado = EstadoPaquete.PENDIENTE;
        this.vehiculoAsignado = null;
    }

    public Paquete(String codigo, Cliente cliente, String destino, double peso) {
        this.idPaquete = 0;
        this.codigo = codigo;
        this.cliente = cliente;
        this.destino = destino;
        this.peso = peso;
        this.estado = EstadoPaquete.PENDIENTE;
        this.vehiculoAsignado = null;
    }

    public int getIdPaquete() {
        return idPaquete;
    }

    public void setIdPaquete(int idPaquete) {
        this.idPaquete = idPaquete;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    public void setVehiculoAsignado(Vehiculo vehiculoAsignado) {
        this.vehiculoAsignado = vehiculoAsignado;
    }

    public String getNombreCliente() {
        if (cliente == null) {
            return "Sin cliente";
        }
        return cliente.getNombre();
    }

    public String getPlacaVehiculo() {
        if (vehiculoAsignado == null) {
            return "Sin asignar";
        }
        return vehiculoAsignado.getPlaca();
    }

    @Override
    public String toString() {
        return "Paquete{" + "codigo=" + codigo + ", cliente=" + getNombreCliente()
                + ", destino=" + destino + ", peso=" + peso
                + ", estado=" + estado + ", vehiculo=" + getPlacaVehiculo() + '}';
    }

}
