<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pagos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Gestión de Pagos</h2>
    <a href="<%=request.getContextPath()%>/pago/new" class="btn btn-success mb-3">Nuevo Pago</a>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th><th>Pedido</th><th>Monto</th><th>Método</th><th>Fecha</th><th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${listPago}">
                    <tr>
                        <td>${p.idPago}</td>
                        <td>#${p.idPedido}</td>
                        <td>$ ${p.monto}</td>
                        <td><span class="badge bg-info">${p.metodo}</span></td>
                        <td>${p.fecha}</td>
                        <td>
                            <a href="<%=request.getContextPath()%>/pago/edit?id=${p.idPago}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/pago/delete?id=${p.idPago}" class="btn btn-danger btn-sm"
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