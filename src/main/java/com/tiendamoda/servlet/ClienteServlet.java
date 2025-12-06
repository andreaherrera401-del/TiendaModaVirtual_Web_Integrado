package com.tiendamoda.servlet;

import com.tiendamoda.dao.ClienteDAO;
import com.tiendamoda.entity.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ClienteServlet extends HttpServlet {
    private final ClienteDAO dao = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();
        if (path == null) path = "/list";

        switch (path) {
            case "/new" -> showForm(request, response);
            case "/edit" -> showEditForm(request, response);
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
        List<Cliente> listCliente = dao.listAll();
        System.out.println(listCliente);
        request.setAttribute("listCliente", listCliente);
        request.getRequestDispatcher("/WEB-INF/cliente/list.jsp").forward(request, response);
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/cliente/form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Cliente cliente = dao.findById(id);
        request.setAttribute("cliente", cliente);
        request.getRequestDispatcher("/WEB-INF/cliente/form.jsp").forward(request, response);
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);
        response.sendRedirect(request.getContextPath() + "/cliente");
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Cliente c = new Cliente();
        c.setNombre(request.getParameter("nombre"));
        c.setCorreo(request.getParameter("correo"));
        c.setTelefono(request.getParameter("telefono"));
        c.setDireccion(request.getParameter("direccion"));
        dao.insert(c);
        response.sendRedirect(request.getContextPath() + "/cliente");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Cliente c = new Cliente();
        c.setIdCliente(Integer.parseInt(request.getParameter("id")));
        c.setNombre(request.getParameter("nombre"));
        c.setCorreo(request.getParameter("correo"));
        c.setTelefono(request.getParameter("telefono"));
        c.setDireccion(request.getParameter("direccion"));
        dao.update(c);
        response.sendRedirect(request.getContextPath() + "/cliente");
    }
}