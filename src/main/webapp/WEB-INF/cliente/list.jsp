<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Clientes</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="mb-4 text-primary">Gestión de Clientes</h2>

    <a href="<%=request.getContextPath()%>/cliente/new" class="btn btn-success mb-3">
        Nuevo Cliente
    </a>

    <c:if test="${not empty listCliente}">
        <div class="table-responsive">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Correo</th>
                        <th>Teléfono</th>
                        <th>Dirección</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cliente" items="${listCliente}">
                        <tr>
                            <td>${cliente.idCliente}</td>
                            <td>${cliente.nombre}</td>
                            <td>${cliente.correo}</td>
                            <td>${cliente.telefono}</td>
                            <td>${cliente.direccion}</td>
                            <td>
                                <a href="<%=request.getContextPath()%>/cliente/edit?id=${cliente.idCliente}"
                                   class="btn btn-primary btn-sm">Editar</a>
                                <a href="<%=request.getContextPath()%>/cliente/delete?id=${cliente.idCliente}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('¿Seguro que deseas eliminar este cliente?')">
                                   Eliminar
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>

    <c:if test="${empty listCliente}">
        <div class="alert alert-info">No hay clientes registrados.</div>
    </c:if>

    <a href="<%=request.getContextPath()%>/index.jsp" class="btn btn-secondary mt-3">
        Volver al Dashboard
    </a>
</div>
</body>
</html>