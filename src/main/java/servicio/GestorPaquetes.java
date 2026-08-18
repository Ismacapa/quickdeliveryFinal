/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

import excepciones.RegistroDuplicadoException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.EstadoPaquete;
import modelo.Paquete;
import modelo.Vehiculo;

/**
 *
 * @author Katia
 */
public class GestorPaquetes {

    private final CopyOnWriteArrayList<Paquete> paquetes;

    public GestorPaquetes() {
        paquetes = new CopyOnWriteArrayList<>();
    }

    public void registrarPaquete(Paquete p) throws ValidacionException, 
            RegistroDuplicadoException {
        validar(p);

        if (buscarIndice(p.getCodigo()) != -1) {
            throw new RegistroDuplicadoException(
                    "Ya existe un paquete con el codigo: " + p.getCodigo());
        }

        paquetes.add(p);
    }

    public void editarPaquete(Paquete p) throws ValidacionException, 
            RegistroNoEncontradoException {
        validar(p);

        int indice = buscarIndice(p.getCodigo());
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + p.getCodigo());
        }

        paquetes.set(indice, p);
    }

    public void eliminarPaquete(String codigo) throws ValidacionException, 
            RegistroNoEncontradoException {
        if (esVacio(codigo)) {
            throw new ValidacionException("Debe indicar el codigo del paquete");
        }

        int indice = buscarIndice(codigo);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigo);
        }

        paquetes.remove(indice);
    }

    public void asignarVehiculo(String codigoPaquete, Vehiculo vehiculo) 
            throws ValidacionException, RegistroNoEncontradoException {
        int indice = buscarIndice(codigoPaquete);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigoPaquete);
        }
        if (vehiculo == null) {
            throw new ValidacionException("Debe seleccionar un vehiculo");
        }

        Paquete p = paquetes.get(indice);
        if (p.getPeso() > vehiculo.getCapacidad()) {
            throw new ValidacionException(
                    "El vehiculo no tiene capacidad suficiente para este paquete");
        }

        p.setVehiculoAsignado(vehiculo);
    }
    public void actualizarEstado(String codigo, String nuevoEstado) 
            throws ValidacionException, RegistroNoEncontradoException {
        int indice = buscarIndice(codigo);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigo);
        }

        boolean valido = false;
        for (String e : EstadoPaquete.TODOS) {
            if (e.equalsIgnoreCase(nuevoEstado)) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new ValidacionException("Estado de paquete invalido: " +
                    nuevoEstado);
        }

        paquetes.get(indice).setEstado(nuevoEstado);
    }

    public Paquete buscarPaquete(String codigo) {
        int indice = buscarIndice(codigo);
        if (indice == -1) {
            return null;
        }
        return paquetes.get(indice);
    }

    public ArrayList<Paquete> listarPaquetes() {
        return new ArrayList<>(paquetes);
    }

    private int buscarIndice(String codigo) {
        for (int i = 0; i < paquetes.size(); i++) {
            if (paquetes.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    private void validar(Paquete p) throws ValidacionException {

        if (p == null) {
            throw new ValidacionException("El paquete no puede ser nulo");
        }

        if (esVacio(p.getCodigo())) {
            throw new ValidacionException("El codigo del paquete es obligatorio");
        }

        if (p.getCliente() == null) {
            throw new ValidacionException("Debe seleccionar el cliente");
        }

        if (esVacio(p.getDestino())) {
            throw new ValidacionException("El destino es obligatorio");
        }

        if (p.getPeso() <= 0) {
            throw new ValidacionException("El peso debe ser mayor a cero");
        }

    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

}
