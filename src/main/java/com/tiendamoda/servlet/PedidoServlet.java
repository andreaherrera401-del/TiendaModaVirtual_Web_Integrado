package com.tiendamoda.servlet;

import com.tiendamoda.dao.ClienteDAO;
import com.tiendamoda.dao.PedidoDAO;
import com.tiendamoda.entity.Pedido;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class PedidoServlet extends HttpServlet {
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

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
        request.setAttribute("listPedido", pedidoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pedido/list.jsp").forward(request, response);
    }

    private void newForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listClientes", clienteDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pedido/form.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("pedido", pedidoDAO.findById(id));
        request.setAttribute("listClientes", clienteDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/pedido/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Pedido p = new Pedido();
        p.setFecha(request.getParameter("fecha"));
        p.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
        p.setEstado(request.getParameter("estado"));
        pedidoDAO.insert(p);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Pedido p = new Pedido();
        p.setIdPedido(Integer.parseInt(request.getParameter("id")));
        p.setFecha(request.getParameter("fecha"));
        p.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
        p.setEstado(request.getParameter("estado"));
        pedidoDAO.update(p);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        pedidoDAO.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("list");
    }
}