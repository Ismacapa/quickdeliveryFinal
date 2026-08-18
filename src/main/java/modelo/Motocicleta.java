/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public class Motocicleta extends Vehiculo {

    public Motocicleta() {
        super();
    }

    public Motocicleta(String placa, String modelo, double capacidad, String conductorAsignado) {
        super(placa, modelo, capacidad, conductorAsignado);
    }

    @Override
    public double capacidadMaxima() {
        return 150;
    }

    @Override
    public String getTipo() {
        return "Motocicleta";
    }

}
