package com.tiendamoda.dao;

import com.tiendamoda.ConexionSQLite;
import com.tiendamoda.entity.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private Connection conn = ConexionSQLite.getConnection();

    public List<Usuario> listAll() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Usuario ORDER BY Nombre";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("IdUsuario"),
                        rs.getString("Nombre"),
                        rs.getString("Correo"),
                        rs.getString("Contrasena"),
                        rs.getString("Rol")
                );
                lista.add(u);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public Usuario findById(int id) {
        Usuario u = null;
        String sql = "SELECT * FROM Usuario WHERE IdUsuario = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario(
                            rs.getInt("IdUsuario"),
                            rs.getString("Nombre"),
                            rs.getString("Correo"),
                            rs.getString("Contrasena"),
                            rs.getString("Rol")
                    );
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return u;
    }

    public void insert(Usuario u) {
        String sql = "INSERT INTO Usuario (Nombre, Correo, Contrasena, Rol) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getContrasena());
            ps.setString(4, u.getRol());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(Usuario u) {
        String sql = "UPDATE Usuario SET Nombre = ?, Correo = ?, Rol = ?" +
                (u.getContrasena() != null && !u.getContrasena().isEmpty() ? ", Contrasena = ?" : "") +
                " WHERE IdUsuario = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getRol());
            if (u.getContrasena() != null && !u.getContrasena().isEmpty()) {
                ps.setString(4, u.getContrasena());
                ps.setInt(5, u.getIdUsuario());
            } else {
                ps.setInt(4, u.getIdUsuario());
            }
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Usuario WHERE IdUsuario = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Usuario login(String correo, String contrasena) {
        Usuario u = null;
        String sql = "SELECT * FROM Usuario WHERE Correo = ? AND Contrasena = ?";

        // IMPRIMIR CONSULTA CON VALORES REALES (para depuración)
        System.out.println("╔═══════════════════════════════════════════════════");
        System.out.println("   LOGIN INTENTADO");
        System.out.println("╠═══════════════════════════════════════════════════");
        System.out.println("   SQL: " + sql);
        System.out.println("   Parámetro 1 (Correo):    " + correo);
        System.out.println("   Parámetro 2 (Contraseña): " + contrasena);
        System.out.println("╚═══════════════════════════════════════════════════");

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasena);

            // Opcional: ver la consulta "resuelta" (solo para debug)
            System.out.println("Consulta ejecutada → SELECT * FROM Usuario WHERE Correo = '" + correo + "' AND Contrasena = '" + contrasena + "'");

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario(
                            rs.getInt("IdUsuario"),
                            rs.getString("Nombre"),
                            rs.getString("Correo"),
                            rs.getString("Contrasena"),
                            rs.getString("Rol")
                    );
                    System.out.println("LOGIN EXITOSO → Usuario: " + u.getNombre() + " | Rol: " + u.getRol());
                } else {
                    System.out.println("LOGIN FALLIDO → No existe usuario con esas credenciales");
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR EN BASE DE DATOS DURANTE LOGIN:");
            e.printStackTrace();
        }

        return u;
    }
}
