package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private Connection connection = ConexionSQLite.getConnection();
    public List<Cliente> listAll() {
        List<Cliente> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Cliente";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente(rs.getInt("IdCliente"), rs.getString("Nombre"), rs.getString("Correo"), rs.getString("Telefono"), rs.getString("Direccion"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public Cliente findById(int id) {
        Cliente c = null;
        try {
            String sql = "SELECT * FROM Cliente WHERE IdCliente = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Cliente(rs.getInt("IdCliente"), rs.getString("Nombre"), rs.getString("Correo"), rs.getString("Telefono"), rs.getString("Direccion"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
    public void insert(Cliente c) {
        try {
            String sql = "INSERT INTO Cliente (Nombre, Correo, Telefono, Direccion) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void update(Cliente c) {
        try {
            String sql = "UPDATE Cliente SET Nombre = ?, Correo = ?, Telefono = ?, Direccion = ? WHERE IdCliente = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());
            ps.setInt(5, c.getIdCliente());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void delete(int id) {
        try {
            String sql = "DELETE FROM Cliente WHERE IdCliente = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
