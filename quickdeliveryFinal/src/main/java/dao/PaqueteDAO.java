package dao;

import db.ConexionBD;
import excepciones.PersistenciaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import modelo.Cliente;
import modelo.Paquete;

/**
 * 
 * @author Grupo 5
 */
public class PaqueteDAO {

    public void insertar(Paquete paquete) throws PersistenciaException {

        if (paquete.getCliente() == null || paquete.getCliente().getIdCliente() <= 0) {
            throw new PersistenciaException(
                    "El paquete " + paquete.getCodigo()
                    + " no tiene un cliente valido (debe registrarse primero con ClienteDAO)");
        }

        String sql = "INSERT INTO paquetes (codigo_paquete, id_cliente, descripcion, "
                + "direccion_entrega, peso_kg, id_estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion()) {

            int idEstado = obtenerIdEstado(conn, paquete.getEstado());

            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, paquete.getCodigo());
                ps.setInt(2, paquete.getCliente().getIdCliente());
                ps.setString(3, paquete.getNombreCliente());
                ps.setString(4, paquete.getDestino());
                ps.setDouble(5, paquete.getPeso());
                ps.setInt(6, idEstado);

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        paquete.setIdPaquete(rs.getInt(1));
                    }
                }
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo registrar el paquete: "
                    + paquete.getCodigo(), ex);
        }
    }

    public void actualizar(Paquete paquete) throws PersistenciaException {

        String sql = "UPDATE paquetes SET id_cliente = ?, descripcion = ?, "
                + "direccion_entrega = ?, peso_kg = ?, id_estado = ? WHERE codigo_paquete = ?";

        try (Connection conn = ConexionBD.obtenerConexion()) {

            int idEstado = obtenerIdEstado(conn, paquete.getEstado());

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, paquete.getCliente().getIdCliente());
                ps.setString(2, paquete.getNombreCliente());
                ps.setString(3, paquete.getDestino());
                ps.setDouble(4, paquete.getPeso());
                ps.setInt(5, idEstado);
                ps.setString(6, paquete.getCodigo());

                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo actualizar el paquete: "
                    + paquete.getCodigo(), ex);
        }
    }

    public void actualizarEstado(String codigo, String nuevoEstado) throws PersistenciaException {

        String sql = "UPDATE paquetes SET id_estado = ? WHERE codigo_paquete = ?";

        try (Connection conn = ConexionBD.obtenerConexion()) {

            int idEstado = obtenerIdEstado(conn, nuevoEstado);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idEstado);
                ps.setString(2, codigo);
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo actualizar el estado del paquete: "
                    + codigo, ex);
        }
    }

    public void eliminar(String codigo) throws PersistenciaException {

        String sql = "DELETE FROM paquetes WHERE codigo_paquete = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo eliminar el paquete: " + codigo, ex);
        }
    }

    public Paquete obtenerPorCodigo(String codigo) throws PersistenciaException {

        String sql = "SELECT p.id_paquete, p.codigo_paquete, p.direccion_entrega, p.peso_kg, "
                + "ep.nombre_estado, "
                + "c.id_cliente, c.nombre AS cliente_nombre, c.telefono, c.direccion AS cliente_direccion "
                + "FROM paquetes p "
                + "JOIN estados_paquete ep ON p.id_estado = ep.id_estado "
                + "JOIN clientes c ON p.id_cliente = c.id_cliente "
                + "WHERE p.codigo_paquete = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPaquete(rs);
                } else {
                    return null;
                }
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo obtener el paquete: " + codigo, ex);
        }
    }

    public List<Paquete> listarTodos() throws PersistenciaException {

        String sql = "SELECT p.id_paquete, p.codigo_paquete, p.direccion_entrega, p.peso_kg, "
                + "ep.nombre_estado, "
                + "c.id_cliente, c.nombre AS cliente_nombre, c.telefono, c.direccion AS cliente_direccion "
                + "FROM paquetes p "
                + "JOIN estados_paquete ep ON p.id_estado = ep.id_estado "
                + "JOIN clientes c ON p.id_cliente = c.id_cliente "
                + "ORDER BY p.id_paquete";

        List<Paquete> paquetes = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                paquetes.add(mapearPaquete(rs));
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo obtener la lista de paquetes", ex);
        }

        return paquetes;
    }

    /**
     * Traduce el nombre de estado (String usado por modelo.Paquete /
     * modelo.EstadoPaquete) al id_estado de la tabla estados_paquete.
     */
    private int obtenerIdEstado(Connection conn, String nombreEstado) throws SQLException {

        String sql = "SELECT id_estado FROM estados_paquete WHERE nombre_estado = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreEstado);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_estado");
                }
                throw new SQLException("Estado de paquete no reconocido en la base de datos: "
                        + nombreEstado);
            }
        }
    }

    private Paquete mapearPaquete(ResultSet rs) throws SQLException {

        Cliente cliente = new Cliente();
        cliente.setIdCliente(rs.getInt("id_cliente"));
        cliente.setNombre(rs.getString("cliente_nombre"));
        cliente.setTelefono(rs.getString("telefono"));
        cliente.setDireccion(rs.getString("cliente_direccion"));

        Paquete p = new Paquete();
        p.setIdPaquete(rs.getInt("id_paquete"));
        p.setCodigo(rs.getString("codigo_paquete"));
        p.setCliente(cliente);
        p.setDestino(rs.getString("direccion_entrega"));
        p.setPeso(rs.getDouble("peso_kg"));
        p.setEstado(rs.getString("nombre_estado"));

        return p;
    }

}
