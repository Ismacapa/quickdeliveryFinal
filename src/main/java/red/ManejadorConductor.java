/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package red;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.Paquete;
import servicio.GestorPaquetes;

/**
 *
 * @author Katia
 */
public class ManejadorConductor implements Runnable {

    private final Socket socket;
    private final GestorPaquetes gestorPaquetes;
    private final ServidorListener listener;

    public ManejadorConductor(Socket socket, GestorPaquetes gestorPaquetes, 
            ServidorListener listener) {
        this.socket = socket;
        this.gestorPaquetes = gestorPaquetes;
        this.listener = listener;
    }

    @Override
    public void run() {
        DataInputStream entrada;
        DataOutputStream salida;

        try {
            entrada = new DataInputStream(socket.getInputStream());
            salida = new DataOutputStream(socket.getOutputStream());

            salida.writeUTF("BIENVENIDO;Conectado al servidor Quick Delivery S.A.");

            String mensaje;
            boolean continuar = true;
            while (continuar) {
                mensaje = entrada.readUTF();
                
                listener.onEvento(Thread.currentThread().getName() + " recibió " + mensaje);

                if (mensaje.equalsIgnoreCase("SALIR")) {
                    salida.writeUTF("OK;Conexion finalizada");
                    continuar = false;
                    continue;
                }

                if (mensaje.equalsIgnoreCase("LISTAR")) {
                    ArrayList<Paquete> paquetes = gestorPaquetes.listarPaquetes();
                    for (Paquete p : paquetes) {
                        salida.writeUTF(
                                "PAQUETE;" + p.getCodigo() + ";" + p.getDestino() + 
                                        ";" + p.getEstado());
                    }
                    salida.writeUTF("FIN");
                    continue;
                }

                String[] partes = mensaje.split(";");
                if (partes.length == 3 && partes[0].equalsIgnoreCase(
                        "ACTUALIZAR")) {
                    try {
                        gestorPaquetes.actualizarEstado(partes[1], partes[2]);
                        salida.writeUTF("OK;Paquete " + partes[1] +
                                " actualizado a " + partes[2]);
                        listener.onPaqueteActualizado();
                    } catch (ValidacionException | RegistroNoEncontradoException ex) {
                        salida.writeUTF("ERROR;" + ex.getMessage());
                    } finally {
                        listener.onEvento(
                                "Solicitud de actualizacion recibida para el paquete " 
                                        + partes[1]);
                    }
                } else {
                    salida.writeUTF("ERROR;Comando no reconocido");
                }
            }

        } catch (IOException ex) {
            listener.onEvento("Se perdio la conexion con un conductor: " + ex.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ex) {
                //el socket falla
            }
            listener.onEvento("Conductor desconectado");
        }
    }

}
