package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.DetallePedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DetallePedidoDAO {
    private Connection conn = ConexionSQLite.getConnection();

    public List<DetallePedido> listAll() {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = " SELECT d.*, pr.Nombre AS nombreProducto FROM DetallePedido d LEFT JOIN Producto pr ON d.IdProducto = pr.IdProducto  ORDER BY d.IdPedido ";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DetallePedido d = new DetallePedido();
                d.setIdDetalle(rs.getInt("IdDetalle"));
                d.setIdPedido(rs.getInt("IdPedido"));
                d.setIdProducto(rs.getInt("IdProducto"));
                d.setCantidad(rs.getInt("Cantidad"));
                d.setSubtotal(rs.getDouble("Subtotal"));
                d.setNombreProducto(rs.getString("nombreProducto"));
                lista.add(d);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public DetallePedido findById(int id) {
        DetallePedido d = null;
        String sql = "SELECT * FROM DetallePedido WHERE IdDetalle = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    d = new DetallePedido(
                            rs.getInt("IdDetalle"),
                            rs.getInt("IdPedido"),
                            rs.getInt("IdProducto"),
                            rs.getInt("Cantidad"),
                            rs.getDouble("Subtotal")
                    );
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return d;
    }

    public void insert(DetallePedido d) {
        String sql = "INSERT INTO DetallePedido (IdPedido, IdProducto, Cantidad, Subtotal) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdPedido());
            ps.setInt(2, d.getIdProducto());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getSubtotal());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(DetallePedido d) {
        String sql = "UPDATE DetallePedido SET IdPedido = ?, IdProducto = ?, Cantidad = ?, Subtotal = ? WHERE IdDetalle = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdPedido());
            ps.setInt(2, d.getIdProducto());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getSubtotal());
            ps.setInt(5, d.getIdDetalle());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        String sql = "DELETE FROM DetallePedido WHERE IdDetalle = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
