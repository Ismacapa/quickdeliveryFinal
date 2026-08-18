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

import excepciones.ConexionPerdidaException;
import excepciones.ProtocoloInvalidoException;
import excepciones.QuickDeliveryException;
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
                    } catch (QuickDeliveryException ex) {
                        salida.writeUTF("ERROR;" + ex.getMessage());
                    } finally {
                        listener.onEvento(
                                "Solicitud de actualizacion recibida para el paquete " 
                                        + partes[1]);
                    }
                } else {
                    // El mensaje no respeta el protocolo esperado
                    // (comando desconocido o cantidad de parametros
                    // incorrecta). Se registra el incidente y se le
                    // responde al conductor, pero el hilo sigue
                    // atendiendo el resto de la conversacion en vez de
                    // cerrarse.
                    ProtocoloInvalidoException ex = new ProtocoloInvalidoException(
                            "Comando no reconocido o mal formado: " + mensaje);
                    listener.onEvento(Thread.currentThread().getName() +
                            " envio un mensaje invalido: " + ex.getMessage());
                    salida.writeUTF("ERROR;" + ex.getMessage());
                }
            }

        } catch (IOException ex) {
            ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "Se perdio la conexion con un conductor", ex);
            listener.onEvento(cpe.getMessage() + ": " + ex.getMessage());
        } catch (Exception ex) {
            // Ultimo recurso: cualquier error no previsto en este hilo se
            // registra y se cierra unicamente esta conexion, sin afectar
            // al resto de conductores conectados ni al servidor.
            listener.onEvento("Error inesperado atendiendo a " +
                    Thread.currentThread().getName() + ": " + ex.getMessage());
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
