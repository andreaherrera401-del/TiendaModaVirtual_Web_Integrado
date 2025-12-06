package com.tiendamoda.servlet.rest;

import com.google.gson.Gson;
import com.tiendamoda.dao.PagoDAO;
import com.tiendamoda.entity.Pago;
import jakarta.servlet.http.*;
import java.io.IOException;

public class PagoRestServlet extends HttpServlet {
    private final PagoDAO dao = new PagoDAO();
    private final Gson gson = new Gson();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json"); resp.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            resp.getWriter().print(gson.toJson(dao.listAll()));
        } else {
            int id = Integer.parseInt(path.substring(1));
            Pago p = dao.findById(id);
            resp.getWriter().print(p != null ? gson.toJson(p) : "{\"error\": \"No encontrado\"}");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Pago p = gson.fromJson(req.getReader(), Pago.class);
        dao.insert(p);
        resp.setStatus(201);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getPathInfo().substring(1));
        Pago p = gson.fromJson(req.getReader(), Pago.class);
        p.setIdPago(id);
        dao.update(p);
        resp.getWriter().print(gson.toJson(p));
    }

    @Override protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        dao.delete(Integer.parseInt(req.getPathInfo().substring(1)));
        resp.setStatus(204);
    }
}
