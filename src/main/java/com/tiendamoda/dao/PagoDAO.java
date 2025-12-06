package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Pago;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO {
    private Connection conn = ConexionSQLite.getConnection();

    public List<Pago> listAll() {
        List<Pago> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pago ORDER BY Fecha DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pago p = new Pago(
                        rs.getInt("IdPago"),
                        rs.getInt("IdPedido"),
                        rs.getDouble("Monto"),
                        rs.getString("Metodo"),
                        rs.getString("Fecha")
                );
                lista.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Pago findById(int id) {
        Pago p = null;
        String sql = "SELECT * FROM Pago WHERE IdPago = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Pago(
                            rs.getInt("IdPago"),
                            rs.getInt("IdPedido"),
                            rs.getDouble("Monto"),
                            rs.getString("Metodo"),
                            rs.getString("Fecha")
                    );
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return p;
    }

    public void insert(Pago p) {
        String sql = "INSERT INTO Pago (IdPedido, Monto, Metodo, Fecha) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPedido());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getMetodo());
            ps.setString(4, p.getFecha());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(Pago p) {
        String sql = "UPDATE Pago SET IdPedido = ?, Monto = ?, Metodo = ?, Fecha = ? WHERE IdPago = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPedido());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getMetodo());
            ps.setString(4, p.getFecha());
            ps.setInt(5, p.getIdPago());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Pago WHERE IdPago = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
