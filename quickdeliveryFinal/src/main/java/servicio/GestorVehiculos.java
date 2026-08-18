/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;
import java.util.Locale;

import dao.VehiculoDAO;
import excepciones.PersistenciaException;
import excepciones.RegistroDuplicadoException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.EstadoVehiculo;
import modelo.Vehiculo;

/**
 * Ahora delega toda la persistencia al VehiculoDAO (tabla "vehiculos" en
 * quickdelivery_db) en lugar de guardar solamente en memoria.
 *
 * @author Katia
 */
public class GestorVehiculos {

    private final VehiculoDAO vehiculoDAO;

    public GestorVehiculos() {
        this.vehiculoDAO = new VehiculoDAO();
    }

    public void registrarVehiculo(Vehiculo v) throws ValidacionException,
            RegistroDuplicadoException, PersistenciaException {
        validar(v);

        if (buscarVehiculo(v.getPlaca()) != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe un vehiculo con la placa: " + v.getPlaca());
        }

        vehiculoDAO.insertar(v);
    }

    public void editarVehiculo(Vehiculo v) throws ValidacionException,
            RegistroNoEncontradoException, PersistenciaException {
        validar(v);

        if (buscarVehiculo(v.getPlaca()) == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un vehiculo con la placa: " + v.getPlaca());
        }

        vehiculoDAO.actualizar(v);
    }

    public void eliminarVehiculo(String placa) throws ValidacionException,
            RegistroNoEncontradoException, PersistenciaException {
        if (esVacio(placa)) {
            throw new ValidacionException("Debe indicar la placa del vehiculo");
        }

        if (buscarVehiculo(placa) == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un vehiculo con la placa: " + placa);
        }

        vehiculoDAO.eliminar(normalizarClave(placa));
    }

    public Vehiculo buscarVehiculo(String placa) {
        if (esVacio(placa)) {
            return null;
        }
        String clave = normalizarClave(placa);
        for (Vehiculo v : listarVehiculos()) {
            if (normalizarClave(v.getPlaca()).equals(clave)) {
                return v;
            }
        }
        return null;
    }

    public ArrayList<Vehiculo> listarVehiculos() {
        try {
            return new ArrayList<>(vehiculoDAO.listarTodos());
        } catch (PersistenciaException ex) {
            return new ArrayList<>();
        }
    }

    public ArrayList<Vehiculo> listarDisponibles() {
        ArrayList<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo v : listarVehiculos()) {
            if (EstadoVehiculo.DISPONIBLE.equalsIgnoreCase(v.getEstado())) {
                disponibles.add(v);
            }
        }
        return disponibles;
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

    private String normalizarClave(String placa) {
        return placa.trim().toUpperCase(Locale.ROOT);
    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
