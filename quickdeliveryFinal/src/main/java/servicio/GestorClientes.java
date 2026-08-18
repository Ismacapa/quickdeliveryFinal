/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;
import java.util.List;

import dao.ClienteDAO;
import excepciones.PersistenciaException;
import excepciones.RegistroDuplicadoException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.Cliente;

/**
 * Ahora delega toda la persistencia al ClienteDAO (tabla "clientes" en
 * quickdelivery_db) en lugar de guardar solamente en memoria.
 *
 * @author Katia
 */
public class GestorClientes {

    private final ClienteDAO clienteDAO;

    public GestorClientes() {
        this.clienteDAO = new ClienteDAO();
    }

    public void registrarCliente(Cliente c) throws ValidacionException,
            RegistroDuplicadoException, PersistenciaException {
        validar(c);

        if (buscarCliente(c.getNombre()) != null) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente con el nombre: " + c.getNombre());
        }

        clienteDAO.insertar(c);
    }

    public void editarCliente(String nombreOriginal, Cliente c) throws
            ValidacionException, RegistroNoEncontradoException, PersistenciaException {
        validar(c);

        Cliente existente = buscarCliente(nombreOriginal);
        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un cliente con el nombre: " + nombreOriginal);
        }

        c.setIdCliente(existente.getIdCliente());
        clienteDAO.actualizar(c);
    }

    public void eliminarCliente(String nombre) throws ValidacionException,
            RegistroNoEncontradoException, PersistenciaException {
        if (esVacio(nombre)) {
            throw new ValidacionException("Debe indicar el nombre del cliente");
        }

        Cliente existente = buscarCliente(nombre);
        if (existente == null) {
            throw new RegistroNoEncontradoException(
                    "No existe un cliente con el nombre: " + nombre);
        }

        clienteDAO.eliminar(existente.getIdCliente());
    }

    public Cliente buscarCliente(String nombre) {
        if (esVacio(nombre)) {
            return null;
        }
        try {
            for (Cliente c : clienteDAO.listarTodos()) {
                if (c.getNombre().equalsIgnoreCase(nombre)) {
                    return c;
                }
            }
        } catch (PersistenciaException ex) {
            // Si falla la conexion se trata como "no encontrado" en vez de
            // tumbar la busqueda; el error real se ve al listar/registrar.
        }
        return null;
    }

    public ArrayList<Cliente> listarClientes() {
        try {
            List<Cliente> lista = clienteDAO.listarTodos();
            return new ArrayList<>(lista);
        } catch (PersistenciaException ex) {
            return new ArrayList<>();
        }
    }

    private void validar(Cliente c) throws ValidacionException {

        if (c == null) {
            throw new ValidacionException("El cliente no puede ser nulo");
        }

        if (esVacio(c.getNombre())) {
            throw new ValidacionException("El nombre del cliente es obligatorio");
        }

        if (esVacio(c.getTelefono())) {
            throw new ValidacionException("El telefono del cliente es obligatorio");
        }

        if (esVacio(c.getDireccion())) {
            throw new ValidacionException("La direccion del cliente es obligatoria");
        }

    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

}
