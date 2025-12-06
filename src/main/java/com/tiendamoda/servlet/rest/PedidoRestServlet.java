package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.PedidoDAO;
import com.tiendamoda.entity.Pedido;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class PedidoRestServlet extends HttpServlet {
    private final PedidoDAO dao = new PedidoDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            Pedido p = dao.findById(id);
            resp.getWriter().print(p != null ? gson.toJson(p) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Pedido p = gson.fromJson(req.getReader(), Pedido.class);
        dao.insert(p);
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        Pedido p = gson.fromJson(req.getReader(), Pedido.class);
        p.setIdPedido(id);
        dao.update(p);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        dao.delete(Integer.parseInt(req.getPathInfo().substring(1)));
        resp.setStatus(204);
    }
}