/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public class EstadoVehiculo {

    public static final String DISPONIBLE = "DISPONIBLE";
    public static final String EN_RUTA = "EN_RUTA";
    public static final String MANTENIMIENTO = "MANTENIMIENTO";

    public static final String[] TODOS = {DISPONIBLE, EN_RUTA, MANTENIMIENTO};

    private EstadoVehiculo() {
    }

}
