package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.EnvioDAO;
import com.tiendamoda.entity.Envio;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class EnvioRestServlet extends HttpServlet {
    private final EnvioDAO dao = new EnvioDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            Envio e = dao.findById(id);
            resp.getWriter().print(e != null ? gson.toJson(e) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Envio e = gson.fromJson(req.getReader(), Envio.class);
        try {
            dao.insert(e);
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(e));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        Envio e = gson.fromJson(req.getReader(), Envio.class);
        e.setIdEnvio(id);
        dao.update(e);
        resp.getWriter().print(gson.toJson(e));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        dao.delete(Integer.parseInt(req.getPathInfo().substring(1)));
        resp.setStatus(204);
    }
}
