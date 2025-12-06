<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user == null}"><c:redirect url="/login.jsp"/></c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${pago != null ? "Editar" : "Nuevo"} Pago</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>${pago != null ? "Editar" : "Registrar"} Pago</h2>
        <form action="${pago != null ? 'update' : 'insert'}" method="post">
            <c:if test="${pago != null}">
                <input type="hidden" name="id" value="${pago.idPago}">
            </c:if>
            <div class="mb-3">
                <label>Pedido</label>
                <select name="idPedido" class="form-select" required>
                    <option value="">-- Seleccionar Pedido --</option>
                    <c:forEach var="ped" items="${listPedidos}">
                        <option value="${ped.idPedido}" ${pago.idPedido == ped.idPedido ? 'selected' : ''}>
                            Pedido #${ped.idPedido} - ${ped.fecha}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label>Monto</label>
                    <input type="number" step="0.01" name="monto" class="form-control" value="${pago.monto}" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label>Método de Pago</label>
                    <select name="metodo" class="form-select" required>
                        <option value="Tarjeta" ${pago.metodo == 'Tarjeta' ? 'selected' : ''}>Tarjeta</option>
                        <option value="Transferencia" ${pago.metodo == 'Transferencia' ? 'selected' : ''}>Transferencia</option>
                        <option value="Efectivo" ${pago.metodo == 'Efectivo' ? 'selected' : ''}>Efectivo</option>
                        <option value="PayPal" ${pago.metodo == 'PayPal' ? 'selected' : ''}>PayPal</option>
                    </select>
                </div>
            </div>
            <div class="mb-3">
                <label>Fecha (YYYY-MM-DD)</label>
                <input type="text" name="fecha" class="form-control" value="${pago.fecha}"
                       placeholder="2025-12-05" required pattern="\d{4}-\d{2}-\d{2}">
            </div>
            <button type="submit" class="btn btn-primary">Guardar Pago</button>
            <a href="<%=request.getContextPath()%>/pago" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
</body>
</html>