package com.tiendamoda.servlet;

import com.tiendamoda.dao.EnvioDAO;
import com.tiendamoda.dao.PedidoDAO;
import com.tiendamoda.entity.Envio;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

public class EnvioServlet extends HttpServlet {
    private final EnvioDAO envioDAO = new EnvioDAO();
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
            case "/insert" -> {
                try {
                    insert(request, response);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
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
        request.setAttribute("listEnvio", envioDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/envio/list.jsp").forward(request, response);
    }

    private void newForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/envio/form.jsp").forward(request, response);
    }

    private void editForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("envio", envioDAO.findById(id));
        request.setAttribute("listPedidos", pedidoDAO.listAll());
        request.getRequestDispatcher("/WEB-INF/envio/form.jsp").forward(request, response);
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException, SQLException {
        Envio e = new Envio();
        e.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        e.setDireccion(request.getParameter("direccion"));
        e.setFechaEnvio(request.getParameter("fechaEnvio"));
        e.setEstado(request.getParameter("estado"));
        envioDAO.insert(e);
        response.sendRedirect("list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Envio e = new Envio();
        e.setIdEnvio(Integer.parseInt(request.getParameter("id")));
        e.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        e.setDireccion(request.getParameter("direccion"));
        e.setFechaEnvio(request.getParameter("fechaEnvio"));
        e.setEstado(request.getParameter("estado"));
        envioDAO.update(e);
        response.sendRedirect("list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        envioDAO.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("list");
    }
}