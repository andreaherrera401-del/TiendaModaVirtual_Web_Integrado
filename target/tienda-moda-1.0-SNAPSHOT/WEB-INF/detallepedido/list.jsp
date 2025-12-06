<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Detalles de Pedido</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Detalles de Pedidos</h2>
    <a href="<%=request.getContextPath()%>/detallepedido/new" class="btn btn-success mb-3">Agregar Detalle</a>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID Detalle</th>
                    <th>Pedido</th>
                    <th>Producto</th>
                    <th>Cantidad</th>
                    <th>Subtotal</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="d" items="${listDetalle}">
                    <tr>
                        <td>${d.idDetalle}</td>
                        <td>#${d.idPedido}</td>
                        <td>${d.nombreProducto}</td>
                        <td>${d.cantidad}</td>
                        <td>$ ${d.subtotal}</td>
                        <td>
                            <a href="<%=request.getContextPath()%>/detallepedido/edit?id=${d.idDetalle}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/detallepedido/delete?id=${d.idDetalle}" class="btn btn-danger btn-sm"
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