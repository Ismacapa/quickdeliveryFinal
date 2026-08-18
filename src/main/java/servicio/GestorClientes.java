/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;

import excepciones.RegistroDuplicadoException;
import excepciones.RegistroNoEncontradoException;
import excepciones.ValidacionException;
import modelo.Cliente;

/**
 *
 * @author Katia
 */
public class GestorClientes {

    private ArrayList<Cliente> clientes;

    public GestorClientes() {
        clientes = new ArrayList<>();
    }

    public void registrarCliente(Cliente c) throws ValidacionException,
            RegistroDuplicadoException {
        validar(c);

        if (buscarIndice(c.getNombre()) != -1) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente con el nombre: " + c.getNombre());
        }

        clientes.add(c);
    }

    public void editarCliente(String nombreOriginal, Cliente c) throws 
            ValidacionException, RegistroNoEncontradoException {
        validar(c);

        int indice = buscarIndice(nombreOriginal);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un cliente con el nombre: " + nombreOriginal);
        }

        clientes.set(indice, c);
    }

    public void eliminarCliente(String nombre) throws ValidacionException, 
            RegistroNoEncontradoException {
        if (esVacio(nombre)) {
            throw new ValidacionException("Debe indicar el nombre del cliente");
        }

        int indice = buscarIndice(nombre);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe un cliente con el nombre: " + nombre);
        }

        clientes.remove(indice);
    }

    public Cliente buscarCliente(String nombre) {
        int indice = buscarIndice(nombre);
        if (indice == -1) {
            return null;
        }
        return clientes.get(indice);
    }

    public ArrayList<Cliente> listarClientes() {
        return clientes;
    }

    private int buscarIndice(String nombre) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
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
