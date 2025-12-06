<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pedidos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h Geological2 class="mb-4">Gestión de Pedidos</h2>
    <a href="<%=request.getContextPath()%>/pedido/new" class="btn btn-success mb-3">Nuevo Pedido</a>
    <div class="table-responsive">
        <table class="table table-striped table-hover">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Fecha</th>
                    <th>Cliente</th>
                    <th>Estado</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${listPedido}">
                    <tr>
                        <td>${p.idPedido}</td>
                        <td>${p.fecha}</td>
                        <td>${p.nombreCliente}</td>
                        <td>
                            <span class="badge ${p.estado == 'Completado' ? 'bg-success' : p.estado == 'Pendiente' ? 'bg-warning' : 'bg-secondary'}">
                                ${p.estado}
                            </span>
                        </td>
                        <td>
                            <a href="<%=request.getContextPath()%>/pedido/edit?id=${p.idPedido}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/pedido/delete?id=${p.idPedido}" class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Eliminar pedido?')">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
    <a href="<%=request.getContextPath()%>/index.jsp" class="btn btn-secondary">Volver al Dashboard</a>
</div>
</body>
</html>