package com.tiendamoda.servlet;

import com.tiendamoda.dao.ProductoDAO;
import com.tiendamoda.entity.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductoServlet extends HttpServlet {

    private final ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getPathInfo() == null ? "/list" : request.getPathInfo();

        switch (action) {
            case "/new" -> request.getRequestDispatcher("/WEB-INF/producto/form.jsp").forward(request, response);
            case "/edit" -> edit(request, response);
            case "/delete" -> delete(request, response);
            case "/insert" -> insert(request, response);
            case "/update" -> update(request, response);
            default -> list(request, response); // incluye /list y cualquier otra ruta
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }


    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Producto> lista = dao.listAll();
        request.setAttribute("listProducto", lista);
        request.getRequestDispatcher("/WEB-INF/producto/list.jsp").forward(request, response);
    }


    private void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Producto producto = dao.findById(id);
        request.setAttribute("producto", producto);
        request.getRequestDispatcher("/WEB-INF/producto/form.jsp").forward(request, response);
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.delete(id);

        response.sendRedirect(request.getContextPath() + "/producto/list");
    }


    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Producto p = new Producto();
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));
        p.setStock(Integer.parseInt(request.getParameter("stock")));
        p.setCategoria(request.getParameter("categoria"));

        dao.insert(p);

        response.sendRedirect(request.getContextPath() + "/producto/list");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Producto p = new Producto();
        p.setIdProducto(Integer.parseInt(request.getParameter("id")));
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));
        p.setStock(Integer.parseInt(request.getParameter("stock")));
        p.setCategoria(request.getParameter("categoria"));

        dao.update(p);

        response.sendRedirect(request.getContextPath() + "/producto/list");
    }
}