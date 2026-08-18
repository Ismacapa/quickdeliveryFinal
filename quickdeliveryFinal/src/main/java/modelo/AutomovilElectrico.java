/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public class AutomovilElectrico extends Vehiculo {

    public AutomovilElectrico() {
        super();
    }

    public AutomovilElectrico(String placa, String modelo, double capacidad, String conductorAsignado) {
        super(placa, modelo, capacidad, conductorAsignado);
    }

    @Override
    public double capacidadMaxima() {
        return 700;
    }

    @Override
    public String getTipo() {
        return "Automovil Electrico";
    }

}
