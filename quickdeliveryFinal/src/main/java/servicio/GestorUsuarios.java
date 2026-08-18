/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.ArrayList;

import excepciones.AutenticacionException;
import modelo.Usuario;

/**
 *
 * @author Katia
 */
public class GestorUsuarios {

    private ArrayList<Usuario> usuarios;

    public GestorUsuarios() {
        usuarios = new ArrayList<>();
        usuarios.add(new Usuario("jrodriguez", "admin123", "Jose Rodriguez", "jrodriguez@quickdelivery.com", "ADMINISTRADOR"));
        usuarios.add(new Usuario("mgomez", "despa123", "Maria Gomez", "mgomez@quickdelivery.com", "DESPACHADOR"));
        usuarios.add(new Usuario("cvargas", "cond123", "Carlos Vargas", "cvargas@quickdelivery.com", "CONDUCTOR"));
        usuarios.add(new Usuario("lmora", "cond123", "Laura Mora", "lmora@quickdelivery.com", "CONDUCTOR"));
    }

    public Usuario iniciarSesion(String nombreUsuario, String contrasena)
            throws AutenticacionException {

        Usuario encontrado = null;
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                encontrado = u;
                break;
            }
        }

        if (encontrado == null) {
            throw new AutenticacionException("No existe un usuario con ese nombre");
        }
        if (!encontrado.isActivo()) {
            throw new AutenticacionException("El usuario esta inactivo, contacte al administrador");
        }
        if (!encontrado.getContrasena().equals(contrasena)) {
            throw new AutenticacionException("La contrasena ingresada es incorrecta");
        }

        return encontrado;
    }

}
