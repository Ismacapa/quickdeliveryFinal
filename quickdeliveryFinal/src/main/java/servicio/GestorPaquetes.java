/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;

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

    private final ConcurrentMap<String, Paquete> paquetes;

    public GestorPaquetes() {
        paquetes = new ConcurrentHashMap<>();
    }

    public void registrarPaquete(Paquete p) throws ValidacionException,
            RegistroDuplicadoException {
        validar(p);

        String clave = normalizarClave(p.getCodigo());
        Paquete existente = paquetes.putIfAbsent(clave, p);
        if (existente != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe un paquete con el codigo: " + p.getCodigo());
        }
    }

    public void editarPaquete(Paquete p) throws ValidacionException,
            RegistroNoEncontradoException {
        validar(p);

        String clave = normalizarClave(p.getCodigo());
        Paquete anterior = paquetes.replace(clave, p);
        if (anterior == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + p.getCodigo());
        }
    }

    public void eliminarPaquete(String codigo) throws ValidacionException,
            RegistroNoEncontradoException {
        if (esVacio(codigo)) {
            throw new ValidacionException("Debe indicar el codigo del paquete");
        }

        Paquete eliminado = paquetes.remove(normalizarClave(codigo));
        if (eliminado == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigo);
        }
    }

    public void asignarVehiculo(String codigoPaquete, Vehiculo vehiculo)
            throws ValidacionException, RegistroNoEncontradoException {
        if (esVacio(codigoPaquete)) {
            throw new ValidacionException("Debe indicar el codigo del paquete");
        }
        if (vehiculo == null) {
            throw new ValidacionException("Debe seleccionar un vehiculo");
        }

        String clave = normalizarClave(codigoPaquete);
        AtomicBoolean capacidadInsuficiente = new AtomicBoolean(false);

        Paquete actualizado = paquetes.computeIfPresent(clave, (k, p) -> {
            if (p.getPeso() > vehiculo.getCapacidad()) {
                capacidadInsuficiente.set(true);
                return p;
            }
            p.setVehiculoAsignado(vehiculo);
            return p;
        });

        if (actualizado == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigoPaquete);
        }
        if (capacidadInsuficiente.get()) {
            throw new ValidacionException(
                    "El vehiculo no tiene capacidad suficiente para este paquete");
        }
    }

    public void actualizarEstado(String codigo, String nuevoEstado)
            throws ValidacionException, RegistroNoEncontradoException {
        if (esVacio(codigo)) {
            throw new ValidacionException("Debe indicar el codigo del paquete");
        }
        if (esVacio(nuevoEstado)) {
            throw new ValidacionException("Debe indicar el nuevo estado del paquete");
        }

        String estadoValido = obtenerEstadoValido(nuevoEstado);
        if (estadoValido == null) {
            throw new ValidacionException("Estado de paquete invalido: " + nuevoEstado);
        }

        String clave = normalizarClave(codigo);
        Paquete actualizado = paquetes.computeIfPresent(clave, (k, p) -> {
            p.setEstado(estadoValido);
            return p;
        });

        if (actualizado == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un paquete con el codigo: " + codigo);
        }
    }

    public Paquete buscarPaquete(String codigo) {
        if (esVacio(codigo)) {
            return null;
        }
        return paquetes.get(normalizarClave(codigo));
    }

    public ArrayList<Paquete> listarPaquetes() {
        return new ArrayList<>(paquetes.values());
    }

    private String obtenerEstadoValido(String nuevoEstado) {
        for (String e : EstadoPaquete.TODOS) {
            if (e.equalsIgnoreCase(nuevoEstado)) {
                return e;
            }
        }
        return null;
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

    private String normalizarClave(String codigo) {
        return codigo.trim().toUpperCase(Locale.ROOT);
    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
