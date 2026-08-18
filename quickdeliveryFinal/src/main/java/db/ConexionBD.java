package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase responsable unicamente de abrir conexiones JDBC hacia la base de
 * datos quickdelivery_db. No contiene logica de negocio ni SQL de tablas:
 * eso vive en las clases DAO
 *
 * @author Grupo 5
 */
public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/quickdelivery_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String CLAVE = "root";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println("No se pudo cargar el controlador de MySQL: " + ex.getLocalizedMessage());
        }
    }

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, CLAVE);
    }

}
