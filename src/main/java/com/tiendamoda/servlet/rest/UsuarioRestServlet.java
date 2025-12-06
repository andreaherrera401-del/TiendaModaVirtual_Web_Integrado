package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.UsuarioDAO;
import com.tiendamoda.entity.Usuario;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class UsuarioRestServlet extends HttpServlet {
    private final UsuarioDAO dao = new UsuarioDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            List<Usuario> usuarios = dao.listAll();
            resp.getWriter().print(gson.toJson(usuarios));
        } else {
            try {
                int id = Integer.parseInt(pathInfo.substring(1));
                Usuario u = dao.findById(id);
                if (u != null) {
                    // No devolver la contraseña en JSON por seguridad
                    u.setContrasena(null);
                    resp.getWriter().print(gson.toJson(u));
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().print("{\"error\": \"Usuario no encontrado\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().print("{\"error\": \"ID inválido\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        Usuario u = gson.fromJson(req.getReader(), Usuario.class);
        dao.insert(u);
        u.setContrasena(null); // No devolver contraseña
        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.getWriter().print(gson.toJson(u));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            Usuario u = gson.fromJson(req.getReader(), Usuario.class);
            u.setIdUsuario(id);
            dao.update(u);
            u.setContrasena(null);
            resp.getWriter().print(gson.toJson(u));
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().print("{\"error\": \"ID inválido\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            dao.delete(id);
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().print("{\"error\": \"ID inválido\"}");
        }
    }
}
