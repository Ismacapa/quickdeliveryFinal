package dao;

import db.ConexionBD;
import excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import modelo.AutomovilCombustion;
import modelo.AutomovilElectrico;
import modelo.Motocicleta;
import modelo.Vehiculo;

/**
 * DAO para la tabla "vehiculos". El tipo concreto (Motocicleta,
 * AutomovilCombustion, AutomovilElectrico) se resuelve contra la tabla
 * "tipos_vehiculo" usando el nombre devuelto por Vehiculo.getTipo().
 *
 * @author Grupo 5
 */
public class VehiculoDAO {

    public void insertar(Vehiculo vehiculo) throws PersistenciaException {

        String sql = "INSERT INTO vehiculos (id_tipo_vehiculo, marca, modelo, "
                + "placa, capacidad, estado_vehiculo) "
                + "VALUES ((SELECT id_tipo_vehiculo FROM tipos_vehiculo "
                + "WHERE nombre_tipo = ?), ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getTipo());
            ps.setString(2, vehiculo.getModelo());
            ps.setString(3, vehiculo.getModelo());
            ps.setString(4, vehiculo.getPlaca());
            ps.setDouble(5, vehiculo.getCapacidad());
            ps.setString(6, vehiculo.getEstado());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo registrar el vehiculo "
                    + "con placa: " + vehiculo.getPlaca()
                    + " (verifique que ejecuto alter_vehiculos.sql)", ex);
        }
    }

    public void actualizar(Vehiculo vehiculo) throws PersistenciaException {

        String sql = "UPDATE vehiculos SET "
                + "id_tipo_vehiculo = (SELECT id_tipo_vehiculo FROM tipos_vehiculo "
                + "WHERE nombre_tipo = ?), "
                + "modelo = ?, capacidad = ?, estado_vehiculo = ? WHERE placa = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getTipo());
            ps.setString(2, vehiculo.getModelo());
            ps.setDouble(3, vehiculo.getCapacidad());
            ps.setString(4, vehiculo.getEstado());
            ps.setString(5, vehiculo.getPlaca());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo actualizar el vehiculo "
                    + "con placa: " + vehiculo.getPlaca(), ex);
        }
    }

    public void eliminar(String placa) throws PersistenciaException {

        String sql = "DELETE FROM vehiculos WHERE placa = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, placa);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo eliminar el vehiculo con "
                    + "placa: " + placa + ". Verifique que no tenga asignaciones "
                    + "o incidencias asociadas.", ex);
        }
    }

    public List<Vehiculo> listarTodos() throws PersistenciaException {

        String sql = "SELECT v.placa, v.modelo, v.capacidad, v.estado_vehiculo, "
                + "tv.nombre_tipo FROM vehiculos v "
                + "JOIN tipos_vehiculo tv ON v.id_tipo_vehiculo = tv.id_tipo_vehiculo "
                + "ORDER BY v.placa";

        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vehiculos.add(mapearVehiculo(rs));
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo obtener la lista de "
                    + "vehiculos (verifique que ejecuto alter_vehiculos.sql)", ex);
        }

        return vehiculos;
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
        String placa = rs.getString("placa");
        String modelo = rs.getString("modelo");
        double capacidad = rs.getDouble("capacidad");
        String estado = rs.getString("estado_vehiculo");
        String tipo = rs.getString("nombre_tipo");

        Vehiculo v;
        if ("Motocicleta".equalsIgnoreCase(tipo)) {
            v = new Motocicleta(placa, modelo, capacidad, "");
        } else if ("Automovil Electrico".equalsIgnoreCase(tipo)) {
            v = new AutomovilElectrico(placa, modelo, capacidad, "");
        } else {
            v = new AutomovilCombustion(placa, modelo, capacidad, "");
        }
        v.setEstado(estado);
        return v;
    }

}
