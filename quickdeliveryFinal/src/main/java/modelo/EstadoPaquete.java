/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Katia
 */
public class EstadoPaquete {

    public static final String PENDIENTE = "Pendiente";
    public static final String EN_TRANSITO = "En Transito";
    public static final String ENTREGADO = "Entregado";
    public static final String INCIDENCIA = "Incidencia";

    public static final String[] TODOS = {PENDIENTE, EN_TRANSITO, ENTREGADO, INCIDENCIA};

    private EstadoPaquete() {
    }

}
