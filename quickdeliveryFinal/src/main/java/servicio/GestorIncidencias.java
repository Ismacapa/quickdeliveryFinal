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
import modelo.Incidencia;
import modelo.TipoIncidencia;

/**
 *
 * @author Katia
 */
public class GestorIncidencias {

    private final CopyOnWriteArrayList<Incidencia> incidencias;

    public GestorIncidencias() {
        incidencias = new CopyOnWriteArrayList<>();
    }

    public void registrarIncidencia(Incidencia i) throws ValidacionException,
            RegistroDuplicadoException {
        validar(i);

        if (buscarIndice(i.getCodigo()) != -1) {
            throw new RegistroDuplicadoException(
                    "Ya existe una incidencia con el codigo: " + i.getCodigo());
        }

        incidencias.add(i);
    }

    public void editarIncidencia(Incidencia i) throws ValidacionException,
            RegistroNoEncontradoException {
        validar(i);

        int indice = buscarIndice(i.getCodigo());
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe una incidencia con el codigo: " + i.getCodigo());
        }

        incidencias.set(indice, i);
    }

    public void eliminarIncidencia(String codigo) throws ValidacionException,
            RegistroNoEncontradoException {
        if (esVacio(codigo)) {
            throw new ValidacionException("Debe indicar el codigo de la incidencia");
        }

        int indice = buscarIndice(codigo);
        if (indice == -1) {
            throw new RegistroNoEncontradoException(
                    "No existe una incidencia con el codigo: " + codigo);
        }

        incidencias.remove(indice);
    }

    public Incidencia buscarIncidencia(String codigo) {
        int indice = buscarIndice(codigo);
        if (indice == -1) {
            return null;
        }
        return incidencias.get(indice);
    }

    public ArrayList<Incidencia> listarIncidencias() {
        return new ArrayList<>(incidencias);
    }

    public ArrayList<Incidencia> listarIncidenciasPorPaquete(String codigoPaquete) {
        ArrayList<Incidencia> resultado = new ArrayList<>();
        for (Incidencia i : incidencias) {
            if (i.getCodigoPaquete().equalsIgnoreCase(codigoPaquete)) {
                resultado.add(i);
            }
        }
        return resultado;
    }

    private int buscarIndice(String codigo) {
        for (int i = 0; i < incidencias.size(); i++) {
            if (incidencias.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    private void validar(Incidencia i) throws ValidacionException {

        if (i == null) {
            throw new ValidacionException("La incidencia no puede ser nula");
        }

        if (esVacio(i.getCodigo())) {
            throw new ValidacionException("El codigo de la incidencia es obligatorio");
        }

        if (i.getPaquete() == null) {
            throw new ValidacionException("Debe seleccionar el paquete asociado");
        }

        if (esVacio(i.getTipoIncidencia())) {
            throw new ValidacionException("Debe seleccionar el tipo de incidencia");
        }

        boolean valido = false;
        for (String t : TipoIncidencia.TODOS) {
            if (t.equalsIgnoreCase(i.getTipoIncidencia())) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new ValidacionException("Tipo de incidencia invalido: "
                    + i.getTipoIncidencia());
        }

        if (esVacio(i.getDescripcion())) {
            throw new ValidacionException("La descripcion es obligatoria");
        }

    }

    private boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

}