/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package red;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import servicio.GestorPaquetes;

/**
 *
 * @author Katia
 */
public class ServidorPaquetes implements Runnable {

    private final int puerto;
    private final GestorPaquetes gestorPaquetes;
    private final ServidorListener listener;
    private ServerSocket servidor;
    private boolean activo;
    private int contadorConductores = 0;

    public ServidorPaquetes(int puerto, GestorPaquetes gestorPaquetes, ServidorListener listener) {
        this.puerto = puerto;
        this.gestorPaquetes = gestorPaquetes;
        this.listener = listener;
        this.activo = false;
    }

    @Override
    public void run() {
        try {
            servidor = new ServerSocket(puerto);
            activo = true;
            listener.onEvento("Servidor iniciado en el puerto " + puerto + ". "
                    + "Esperando conductores...");
            while (activo) {
                Socket socketConductor = servidor.accept();
                contadorConductores++;
                int numeroConductor = contadorConductores;
                
                listener.onEvento("Conductor " + numeroConductor + " conectado desde " + 
                        socketConductor.getInetAddress());

                ManejadorConductor manejador = new ManejadorConductor(
                        socketConductor, gestorPaquetes, listener);
                Thread hiloConductor = new Thread(manejador, "Conductor- " + numeroConductor);
                hiloConductor.start();
            }

        } catch (IOException ex) {
            listener.onEvento("Error en el servidor: " + ex.getMessage());
        } finally {
            listener.onEvento("Servidor detenido");
        }
    }

    public void detener() {
        activo = false;
        try {
            if (servidor != null && !servidor.isClosed()) {
                servidor.close();
            }
        } catch (IOException ex) {
            listener.onEvento("Error al detener el servidor: " + ex.getMessage());
        }
    }

}
