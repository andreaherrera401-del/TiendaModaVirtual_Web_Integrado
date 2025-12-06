package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.DetallePedidoDAO;
import com.tiendamoda.entity.DetallePedido;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DetallePedidoRestServlet extends HttpServlet {
    private final DetallePedidoDAO dao = new DetallePedidoDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            DetallePedido d = dao.findById(id);
            resp.getWriter().print(d != null ? gson.toJson(d) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        DetallePedido d = gson.fromJson(req.getReader(), DetallePedido.class);
        dao.insert(d);
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(d));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        DetallePedido d = gson.fromJson(req.getReader(), DetallePedido.class);
        d.setIdDetalle(id);
        dao.update(d);
        resp.getWriter().print(gson.toJson(d));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        dao.delete(Integer.parseInt(req.getPathInfo().substring(1)));
        resp.setStatus(204);
    }
}
