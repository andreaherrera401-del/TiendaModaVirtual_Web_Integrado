package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Carrito;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarritoDAO {
    private Connection conn = ConexionSQLite.getConnection();

    public List<Carrito> listAll() {

        List<Carrito> lista = new ArrayList<>();
        String sql = "SELECT c.*, cl.Nombre AS nombreCliente FROM Carrito c LEFT JOIN Cliente cl ON c.IdCliente = cl.IdCliente ORDER BY c.Fecha DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrito c = new Carrito();
                c.setIdCarrito(rs.getInt("IdCarrito"));
                c.setIdCliente(rs.getInt("IdCliente"));
                c.setFecha(rs.getString("Fecha"));
                c.setNombreCliente(rs.getString("nombreCliente"));
                lista.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Carrito findById(int id) {
        Carrito c = null;
        String sql = "SELECT * FROM Carrito WHERE IdCarrito = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Carrito(rs.getInt("IdCarrito"), rs.getInt("IdCliente"), rs.getString("Fecha"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return c;
    }

    public void insert(Carrito c) {
        String sql = "INSERT INTO Carrito (IdCliente, Fecha) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdCliente());
            ps.setString(2, c.getFecha());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(Carrito c) {
        String sql = "UPDATE Carrito SET IdCliente = ?, Fecha = ? WHERE IdCarrito = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdCliente());
            ps.setString(2, c.getFecha());
            ps.setInt(3, c.getIdCarrito());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Carrito WHERE IdCarrito = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
