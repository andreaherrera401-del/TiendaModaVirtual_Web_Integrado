<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user == null}"><c:redirect url="/login.jsp"/></c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${carrito != null ? "Editar" : "Nuevo"} Carrito</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>${carrito != null ? "Editar" : "Crear"} Carrito</h2>
        <form action="${carrito != null ? 'update' : 'insert'}" method="post">
            <c:if test="${carrito != null}">
                <input type="hidden" name="id" value="${carrito.idCarrito}">
            </c:if>
            <div class="mb-3">
                <label>Cliente</label>
                <select name="idCliente" class="form-select" required>
                    <option value="">-- Seleccionar Cliente --</option>
                    <c:forEach var="cli" items="${listClientes}">
                        <option value="${cli.idCliente}" ${carrito.idCliente == cli.idCliente ? 'selected' : ''}>
                            ${cli.nombre} - ${cli.correo}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label>Fecha (YYYY-MM-DD)</label>
                <input type="text" name="fecha" class="form-control" value="${carrito.fecha}"
                       placeholder="2025-12-05" required pattern="\d{4}-\d{2}-\d{2}">
            </div>
            <button type="submit" class="btn btn-primary">Guardar Carrito</button>
            <a href="<%=request.getContextPath()%>/carrito" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
</body>
</html>