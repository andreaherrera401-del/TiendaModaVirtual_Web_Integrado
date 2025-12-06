<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carritos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Carritos de Compra</h2>
    <a href="<%=request.getContextPath()%>/carrito/new" class="btn btn-success mb-3">Nuevo Carrito</a>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th><th>Cliente</th><th>Fecha</th><th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="c" items="${listCarrito}">
                    <tr>
                        <td>${c.idCarrito}</td>
                        <td>${c.nombreCliente}</td>
                        <td>${c.fecha}</td>
                        <td>
                            <a href="<%=request.getContextPath()%>/carrito/edit?id=${c.idCarrito}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/carrito/delete?id=${c.idCarrito}" class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Eliminar?')">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
    <a href="<%=request.getContextPath()%>/index.jsp" class="btn btn-secondary">Volver</a>
</div>
</body>
</html>