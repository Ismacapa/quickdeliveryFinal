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

/**
 * 
 * @author Grupo 5
 */
public class ClienteDAO {

    public void insertar(Cliente cliente) throws PersistenciaException {

        String sql = "INSERT INTO clientes (nombre, telefono, direccion) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setIdCliente(rs.getInt(1));
                }
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo registrar el cliente: "
                    + cliente.getNombre(), ex);
        }
    }

    public void actualizar(Cliente cliente) throws PersistenciaException {

        String sql = "UPDATE clientes SET nombre = ?, telefono = ?, direccion = ? WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());
            ps.setInt(4, cliente.getIdCliente());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo actualizar el cliente con id: "
                    + cliente.getIdCliente(), ex);
        }
    }

    public void eliminar(int idCliente) throws PersistenciaException {

        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.executeUpdate();

        } catch (SQLException ex) {
            // Si el cliente tiene paquetes asociados, la FK fk_paquetes_cliente
            throw new PersistenciaException("No se pudo eliminar el cliente con id: "
                    + idCliente + ". Verifique que no tenga paquetes asociados.", ex);
        }
    }

    public Cliente obtenerPorId(int idCliente) throws PersistenciaException {

        String sql = "SELECT id_cliente, nombre, telefono, direccion FROM clientes WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCliente(rs);
                } else {
                    return null;
                }
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo obtener el cliente con id: "
                    + idCliente, ex);
        }
    }

    public List<Cliente> listarTodos() throws PersistenciaException {

        String sql = "SELECT id_cliente, nombre, telefono, direccion FROM clientes ORDER BY nombre";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(mapearCliente(rs));
            }

        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo obtener la lista de clientes", ex);
        }

        return clientes;
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setNombre(rs.getString("nombre"));
        c.setTelefono(rs.getString("telefono"));
        c.setDireccion(rs.getString("direccion"));
        return c;
    }

}
