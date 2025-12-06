package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.ProductoDAO;
import com.tiendamoda.entity.Producto;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ProductoRestServlet extends HttpServlet {
    private final ProductoDAO dao = new ProductoDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            Producto p = dao.findById(id);
            resp.getWriter().print(p != null ? gson.toJson(p) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        Producto p = gson.fromJson(req.getReader(), Producto.class);
        dao.insert(p);
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        Producto p = gson.fromJson(req.getReader(), Producto.class);
        p.setIdProducto(id);
        dao.update(p);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        dao.delete(id);
        resp.setStatus(204);
    }
}
