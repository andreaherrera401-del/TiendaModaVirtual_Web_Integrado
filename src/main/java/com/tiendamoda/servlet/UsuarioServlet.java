package com.tiendamoda.servlet;

import com.tiendamoda.dao.UsuarioDAO;
import com.tiendamoda.entity.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class UsuarioServlet extends HttpServlet {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect("../login.jsp");
            return;
        }

        String action = request.getPathInfo() == null ? "/list" : request.getPathInfo();

        switch (action) {
            case "/new" -> request.getRequestDispatcher("/WEB-INF/usuario/form.jsp").forward(request, response);
            case "/edit" -> editForm(request, response);
            case "/delete" -> delete(request, response);
            case "/insert" -> insert(request, response);
            case "/update" -> update(request, response);
            default -> list(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listUsuario", usuarioDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/usuario/list.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("usuario", usuarioDAO.findById(id));
        request.getRequestDispatcher("/WEB-INF/usuario/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Usuario u = new Usuario();
        u.setNombre(request.getParameter("nombre"));
        u.setCorreo(request.getParameter("correo"));
        u.setContrasena(request.getParameter("contrasena"));
        u.setRol(request.getParameter("rol"));
        usuarioDAO.insert(u);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Usuario u = new Usuario();
        u.setIdUsuario(Integer.parseInt(request.getParameter("id")));
        u.setNombre(request.getParameter("nombre"));
        u.setCorreo(request.getParameter("correo"));
        String pass = request.getParameter("contrasena");
        if (pass != null && !pass.trim().isEmpty()) {
            u.setContrasena(pass);
        }
        u.setRol(request.getParameter("rol"));
        usuarioDAO.update(u);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        // Evitar borrar el usuario actual
        Usuario current = (Usuario) request.getSession().getAttribute("user");
        if (current.getIdUsuario() == id) {
            request.getSession().setAttribute("error", "No puedes eliminar tu propio usuario");
            response.sendRedirect("list");
            return;
        }
        usuarioDAO.delete(id);
        response.sendRedirect("list");
    }
}