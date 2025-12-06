<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Envíos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4">Gestión de Envíos</h2>
    <a href="<%=request.getContextPath()%>/envio/new" class="btn btn-success mb-3">Nuevo Envío</a>
    <div class="table-responsive">
        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th><th>Pedido</th><th>Dirección</th><th>Fecha Envío</th><th>Estado</th><th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="e" items="${listEnvio}">
                    <tr>
                        <td>${e.idEnvio}</td>
                        <td>#${e.idPedido}</td>
                        <td>${e.direccion}</td>
                        <td>${e.fechaEnvio}</td>
                        <td><span class="badge bg-${e.estado == 'Entregado' ? 'success' : 'warning'}">${e.estado}</span></td>
                        <td>
                            <a href="<%=request.getContextPath()%>/envio/edit?id=${e.idEnvio}" class="btn btn-primary btn-sm">Editar</a>
                            <a href="<%=request.getContextPath()%>/envio/delete?id=${e.idEnvio}" class="btn btn-danger btn-sm"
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