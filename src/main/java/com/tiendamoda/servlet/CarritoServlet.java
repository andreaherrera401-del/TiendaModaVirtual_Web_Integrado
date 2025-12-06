package com.tiendamoda.servlet;

import com.tiendamoda.dao.CarritoDAO;
import com.tiendamoda.dao.ClienteDAO;
import com.tiendamoda.entity.Carrito;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class CarritoServlet extends HttpServlet {
    private final CarritoDAO carritoDAO = new CarritoDAO();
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
        request.setAttribute("listCarrito", carritoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/carrito/list.jsp").forward(request, response);
    }

    private void newForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listCarrito", clienteDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/carrito/form.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("carrito", carritoDAO.findById(id));
        request.setAttribute("listClientes", clienteDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/carrito/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Carrito c = new Carrito();
        c.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
        c.setFecha(request.getParameter("fecha"));
        carritoDAO.insert(c);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Carrito c = new Carrito();
        c.setIdCarrito(Integer.parseInt(request.getParameter("id")));
        c.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
        c.setFecha(request.getParameter("fecha"));
        carritoDAO.update(c);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        carritoDAO.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("list");
    }
}