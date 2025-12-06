package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

        private Connection conn = ConexionSQLite.getConnection();

        public List<Pedido> listAll() {
            List<Pedido> lista = new ArrayList<>();
            String sql = "SELECT p.*, c.Nombre AS nombreCliente FROM Pedido p LEFT JOIN Cliente c ON p.IdCliente = c.IdCliente ORDER BY p.Fecha DESC";
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = new Pedido();
                    p.setIdPedido(rs.getInt("IdPedido"));
                    p.setFecha(rs.getString("Fecha"));
                    p.setIdCliente(rs.getInt("IdCliente"));
                    p.setEstado(rs.getString("Estado"));
                    // Campo extra para mostrar nombre del cliente en la vista
                    p.setNombreCliente(rs.getString("nombreCliente"));
                    lista.add(p);
                }
            } catch (SQLException e) { e.printStackTrace(); }
            return lista;
        }

        public Pedido findById(int id) {
            Pedido p = null;
            String sql = "SELECT * FROM Pedido WHERE IdPedido = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        p = new Pedido(rs.getInt("IdPedido"), rs.getString("Fecha"), rs.getInt("IdCliente"), rs.getString("Estado"));
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); }
            return p;
        }

        public void insert(Pedido p) {
            String sql = "INSERT INTO Pedido (Fecha, IdCliente, Estado) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, p.getFecha());
                ps.setInt(2, p.getIdCliente());
                ps.setString(3, p.getEstado());
                ps.executeUpdate();
            } catch (SQLException e) { e.printStackTrace(); }
        }

        public void update(Pedido p) {
            String sql = "UPDATE Pedido SET Fecha = ?, IdCliente = ?, Estado = ? WHERE IdPedido = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, p.getFecha());
                ps.setInt(2, p.getIdCliente());
                ps.setString(3, p.getEstado());
                ps.setInt(4, p.getIdPedido());
                ps.executeUpdate();
            } catch (SQLException e) { e.printStackTrace(); }
        }

        public void delete(int id) {
            String sql = "DELETE FROM Pedido WHERE IdPedido = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (SQLException e) { e.printStackTrace(); }
        }
}

