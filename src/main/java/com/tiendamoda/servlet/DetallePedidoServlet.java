package com.tiendamoda.servlet;

import com.tiendamoda.dao.*;
import com.tiendamoda.entity.DetallePedido;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DetallePedidoServlet extends HttpServlet {
    private final DetallePedidoDAO detalleDAO = new DetallePedidoDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
        request.setAttribute("listDetalle", detalleDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/detallepedido/list.jsp").forward(request, response);
    }

    private void newForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.setAttribute("listProductos", productoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/detallepedido/form.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("detalle", detalleDAO.findById(id));
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.setAttribute("listProductos", productoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/detallepedido/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        DetallePedido d = new DetallePedido();
        d.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        d.setIdProducto(Integer.parseInt(request.getParameter("idProducto")));
        d.setCantidad(Integer.parseInt(request.getParameter("cantidad")));
        d.setSubtotal(Double.parseDouble(request.getParameter("subtotal")));
        detalleDAO.insert(d);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        DetallePedido d = new DetallePedido();
        d.setIdDetalle(Integer.parseInt(request.getParameter("id")));
        d.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        d.setIdProducto(Integer.parseInt(request.getParameter("idProducto")));
        d.setCantidad(Integer.parseInt(request.getParameter("cantidad")));
        d.setSubtotal(Double.parseDouble(request.getParameter("subtotal")));
        detalleDAO.update(d);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        detalleDAO.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("list");
    }
}