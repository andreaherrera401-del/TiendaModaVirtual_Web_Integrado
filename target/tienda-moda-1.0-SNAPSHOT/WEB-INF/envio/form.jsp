<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user == null}"><c:redirect url="/login.jsp"/></c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${envio != null ? "Editar" : "Nuevo"} Envío</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>${envio != null ? "Editar" : "Crear"} Envío</h2>
        <form action="${envio != null ? 'update' : 'insert'}" method="post">
            <c:if test="${envio != null}">
                <input type="hidden" name="id" value="${envio.idEnvio}">
            </c:if>
            <div class="mb-3">
                <label>Pedido</label>
                <select name="idPedido" class="form-select" required>
                    <option value="">-- Seleccionar Pedido --</option>
                    <c:forEach var="p" items="${listPedidos}">
                        <option value="${p.idPedido}" ${envio.idPedido == p.idPedido ? 'selected' : ''}>
                            Pedido #${p.idPedido} - ${p.fecha}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label>Dirección de Envío</label>
                <textarea name="direccion" class="form-control" rows="3" required>${envio.direccion}</textarea>
            </div>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label>Fecha de Envío</label>
                    <input type="text" name="fechaEnvio" class="form-control" value="${envio.fechaEnvio}"
                           placeholder="2025-12-10" pattern="\d{4}-\d{2}-\d{2}">
                </div>
                <div class="col-md-6 mb-3">
                    <label>Estado</label>
                    <select name="estado" class="form-select" required>
                        <option value="En tránsito" ${envio.estado == 'En tránsito' ? 'selected' : ''}>En tránsito</option>
                        <option value="Entregado" ${envio.estado == 'Entregado' ? 'selected' : ''}>Entregado</option>
                        <option  value="Pendiente" ${envio.estado == 'Pendiente' ? 'selected' : ''}>Pendiente</option>
                    </select>
                </div>
            </div>
            <button type="submit" class="btn btn-primary">Guardar Envío</button>
            <a href="<%=request.getContextPath()%>/envio" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
</body>
</html>