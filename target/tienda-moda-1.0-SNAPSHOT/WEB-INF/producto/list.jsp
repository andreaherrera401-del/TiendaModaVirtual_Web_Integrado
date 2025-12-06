<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Productos</h2>
    <a href="<%=request.getContextPath()%>/producto/new" class="btn btn-success mb-3">Nuevo Producto</a>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th><th>Nombre</th><th>Descripción</th><th>Precio</th><th>Stock</th><th>Categoría</th><th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${listProducto}">
                    <tr>
                        <td>${p.idProducto}</td>
                        <td>${p.nombre}</td>
                        <td>${p.descripcion}</td>
                        <td>$ ${p.precio}</td>
                        <td>${p.stock}</td>
                        <td>${p.categoria}</td>
                        <td>
                            <a href="<%=request.getContextPath()%>/producto/edit?id=${p.idProducto}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/producto/delete?id=${p.idProducto}" class="btn btn-danger btn-sm" onclick="return confirm('¿Eliminar?')">Eliminar</a>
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