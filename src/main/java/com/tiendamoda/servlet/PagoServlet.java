package com.tiendamoda.servlet;

import com.tiendamoda.dao.PagoDAO;
import com.tiendamoda.dao.PedidoDAO;
import com.tiendamoda.entity.Pago;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

public class PagoServlet extends HttpServlet {
    private final PagoDAO pagoDAO = new PagoDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect("../login.jsp");
            return;
        }

        String action = request.getPathInfo() == null ? "/list" : request.getPathInfo();

        switch (action) {
            case "/new" -> newForm(request, response);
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
        request.setAttribute("listPago", pagoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pago/list.jsp").forward(request, response);
    }

    private void newForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pago/form.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("pago", pagoDAO.findById(id));
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pago/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Pago p = new Pago();
        p.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        p.setMonto(Double.parseDouble(request.getParameter("monto")));
        p.setMetodo(request.getParameter("metodo"));
        p.setFecha(request.getParameter("fecha"));
        pagoDAO.insert(p);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Pago p = new Pago();
        p.setIdPago(Integer.parseInt(request.getParameter("id")));
        p.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        p.setMonto(Double.parseDouble(request.getParameter("monto")));
        p.setMetodo(request.getParameter("metodo"));
        p.setFecha(request.getParameter("fecha"));
        pagoDAO.update(p);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        pagoDAO.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("list");
    }
}