package com.tiendamoda.servlet;

import com.tiendamoda.dao.UsuarioDAO;
import com.tiendamoda.entity.Usuario;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, jakarta.servlet.ServletException {

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        Usuario usuario = usuarioDAO.login(correo, contrasena);

        if (usuario != null) {
            if (usuario.getRol() == null || usuario.getRol().trim().isEmpty()) {
                usuario.setRol("usuario");
            }
            System.out.println(usuario.getIdUsuario());
            HttpSession session = request.getSession();
            session.setAttribute("user", usuario);
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Correo o contraseña incorrectos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}