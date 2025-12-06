package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.CarritoDAO;
import com.tiendamoda.entity.Carrito;
import jakarta.servlet.http.*;
import java.io.IOException;

public class CarritoRestServlet extends HttpServlet {
    private final CarritoDAO dao = new CarritoDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            Carrito c = dao.findById(id);
            resp.getWriter().print(c != null ? gson.toJson(c) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Carrito c = gson.fromJson(req.getReader(), Carrito.class);
        dao.insert(c);
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(c));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        Carrito c = gson.fromJson(req.getReader(), Carrito.class);
        c.setIdCarrito(id);
        dao.update(c);
        resp.getWriter().print(gson.toJson(c));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        dao.delete(Integer.parseInt(req.getPathInfo().substring(1)));
        resp.setStatus(204);
    }
}
