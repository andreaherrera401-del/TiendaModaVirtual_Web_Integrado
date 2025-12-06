<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${pedido != null ? "Editar" : "Nuevo"} Pedido</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>${pedido != null ? "Editar" : "Crear"} Pedido</h2>
    <form action="${pedido != null ? 'update' : 'insert'}" method="post" class="mt-4">
        <c:if test="${pedido != null}">
            <input type="hidden" name="id" value="${pedido.idPedido}">
        </c:if>
        <div class="row g-3">
            <div class="col-md-6">
                <label class="form-label">Cliente</label>
                <select name="idCliente" class="form-select" required>
                    <option value="">-- Seleccionar Cliente --</option>
                    <c:forEach var="cli" items="${listClientes}">
                        <option value="${cli.idCliente}" ${pedido.idCliente == cli.idCliente ? 'selected' : ''}>
                            ${cli.nombre} (${cli.correo})
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-6">
                <label class="form-label">Estado</label>
                <select name="estado" class="form-select" required>
                    <option value="Pendiente" ${pedido.estado == 'Pendiente' ? 'selected' : ''}>Pendiente</option>
                    <option value="Procesando" ${pedido.estado == 'Procesando' ? 'selected' : ''}>Procesando</option>
                    <option value="Enviado" ${pedido.estado == 'Enviado' ? 'selected' : ''}>Enviado</option>
                    <option value="Completado" ${pedido.estado == 'Completado' ? 'selected' : ''}>Completado</option>
                </select>
            </div>
            <div class="col-12">
                <label class="form-label">Fecha (YYYY-MM-DD)</label>
                <input type="text" name="fecha" class="form-control" value="${pedido.fecha}"
                       placeholder="2025-12-05" required pattern="\d{4}-\d{2}-\d{2}">
            </div>
        </div>
        <div class="mt-4">
            <button type="submit" class="btn btn-primary">Guardar Pedido</button>
            <a href="<%=request.getContextPath()%>/pedido" class="btn btn-secondary ms-2">Cancelar</a>
        </div>
    </form>
</div>
</body>
</html>