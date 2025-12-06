package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Envio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnvioDAO {
    private Connection conn = ConexionSQLite.getConnection();

    public List<Envio> listAll() {
        List<Envio> lista = new ArrayList<>();
        String sql = "SELECT * FROM Envio ORDER BY FechaEnvio DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Envio e = new Envio(
                        rs.getInt("IdEnvio"),
                        rs.getInt("IdPedido"),
                        rs.getString("Direccion"),
                        rs.getString("FechaEnvio"),
                        rs.getString("Estado")
                );
                lista.add(e);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Envio findById(int id) {

        Envio e = null;
        String sql = "SELECT * FROM Envio WHERE IdEnvio = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    e = new Envio(
                            rs.getInt("IdEnvio"),
                            rs.getInt("IdPedido"),
                            rs.getString("Direccion"),
                            rs.getString("FechaEnvio"),
                            rs.getString("Estado")
                    );
                }
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return e;
    }

    public void insert(Envio e) throws SQLException {
        String sql = "INSERT INTO Envio (IdPedido, Direccion, FechaEnvio, Estado) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getIdPedido());
            ps.setString(2, e.getDireccion());
            ps.setString(3, e.getFechaEnvio());
            ps.setString(4, e.getEstado());
            ps.executeUpdate();
        }
    }

    public void update(Envio e) {
        String sql = "UPDATE Envio SET IdPedido = ?, Direccion = ?, FechaEnvio = ?, Estado = ? WHERE IdEnvio = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getIdPedido());
            ps.setString(2, e.getDireccion());
            ps.setString(3, e.getFechaEnvio());
            ps.setString(4, e.getEstado());
            ps.setInt(5, e.getIdEnvio());
            ps.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Envio WHERE IdEnvio = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
