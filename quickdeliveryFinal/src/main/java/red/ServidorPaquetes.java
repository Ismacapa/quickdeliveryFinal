/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package red;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import excepciones.ConexionPerdidaException;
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
        } catch (IOException ex) {
            ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "No se pudo iniciar el servidor en el puerto " + puerto, ex);
            listener.onEvento("Error al iniciar el servidor: " + cpe.getMessage());
            return;
        }

        activo = true;
        listener.onEvento("Servidor iniciado en el puerto " + puerto + ". "
                + "Esperando conductores...");

        while (activo) {
            try {
                Socket socketConductor = servidor.accept();
                contadorConductores++;
                int numeroConductor = contadorConductores;

                listener.onEvento("Conductor " + numeroConductor + " conectado desde " +
                        socketConductor.getInetAddress());

                ManejadorConductor manejador = new ManejadorConductor(
                        socketConductor, gestorPaquetes, listener);
                Thread hiloConductor = new Thread(manejador, "Conductor- " + numeroConductor);
                hiloConductor.start();

            } catch (IOException ex) {
                // Si "activo" ya es false, el error viene de servidor.close()
                // en detener() y es el cierre esperado: no se reporta como fallo.
                if (activo) {
                    ConexionPerdidaException cpe = new ConexionPerdidaException(
                            "No se pudo aceptar la conexion de un conductor", ex);
                    listener.onEvento("Error de comunicacion: " + cpe.getMessage()
                            + ". El servidor sigue activo para el resto de conductores.");
                }
            }
        }

        listener.onEvento("Servidor detenido");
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
