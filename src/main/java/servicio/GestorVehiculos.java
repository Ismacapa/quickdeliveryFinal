/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;

import excepciones.RegistroDuplicadoException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.EstadoVehiculo;
import modelo.Vehiculo;

/**
 *
 * @author Katia
 */
public class GestorVehiculos {

    private ArrayList<Vehiculo> vehiculos;

    public GestorVehiculos() {
        vehiculos = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo v) throws ValidacionException,
            RegistroDuplicadoException {
        validar(v);

        if (buscarIndice(v.getPlaca()) != -1) {
            throw new RegistroDuplicadoException(
                    "Ya existe un vehiculo con la placa: " + v.getPlaca());
        }

        vehiculos.add(v);
    }

    public void editarVehiculo(Vehiculo v) throws ValidacionException,
            RegistroNoEncontradoException {
        validar(v);

        int indice = buscarIndice(v.getPlaca());
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un vehiculo con la placa: " + v.getPlaca());
        }

        vehiculos.set(indice, v);
    }

    public void eliminarVehiculo(String placa) throws ValidacionException, 
            RegistroNoEncontradoException {
        if (esVacio(placa)) {
            throw new ValidacionException("Debe indicar la placa del vehiculo");
        }

        int indice = buscarIndice(placa);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un vehiculo con la placa: " + placa);
        }

        vehiculos.remove(indice);
    }

    public Vehiculo buscarVehiculo(String placa) {
        int indice = buscarIndice(placa);
        if (indice == -1) {
            return null;
        }
        return vehiculos.get(indice);
    }

    public ArrayList<Vehiculo> listarVehiculos() {
        return vehiculos;
    }

    public ArrayList<Vehiculo> listarDisponibles() {
        ArrayList<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (EstadoVehiculo.DISPONIBLE.equalsIgnoreCase(v.getEstado())) {
                disponibles.add(v);
            }
        }
        return disponibles;
    }

    private int buscarIndice(String placa) {
        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getPlaca().equalsIgnoreCase(placa)) {
                return i;
            }
        }
        return -1;
    }

    private void validar(Vehiculo v) throws ValidacionException {

        if (v == null) {
            throw new ValidacionException("El vehiculo no puede ser nulo");
        }

        if (esVacio(v.getPlaca())) {
            throw new ValidacionException("La placa del vehiculo es obligatoria");
        }

        if (esVacio(v.getModelo())) {
            throw new ValidacionException("El modelo del vehiculo es obligatorio");
        }

        if (v.getCapacidad() <= 0) {
            throw new ValidacionException("La capacidad debe ser mayor a cero");
        }
        if (v.getCapacidad() > v.capacidadMaxima()) {
            throw new ValidacionException("La capacidad supera el maximo permitido para "
                    + v.getTipo() + " (" + v.capacidadMaxima() + " kg)");
        }

    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

}
