<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user == null}"><c:redirect url="/login.jsp"/></c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${detalle != null ? "Editar" : "Nuevo"} Detalle de Pedido</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>${detalle != null ? "Editar" : "Agregar"} Detalle</h2>
        <form action="${detalle != null ? 'update' : 'insert'}" method="post">
            <c:if test="${detalle != null}">
                <input type="hidden" name="id" value="${detalle.idDetalle}">
            </c:if>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label>Pedido</label>
                    <select name="idPedido" class="form-select" required>
                        <option value="">-- Seleccionar Pedido --</option>
                        <c:forEach var="p" items="${listPedidos}">
                            <option value="${p.idPedido}" ${detalle.idPedido == p.idPedido ? 'selected' : ''}>
                                Pedido #${p.idPedido} - ${p.fecha} (${p.estado})
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6 mb-3">
                    <label>Producto</label>
                    <select name="idProducto" class="form-select" required onchange="calcularSubtotal()">
                        <option value="">-- Seleccionar Producto --</option>
                        <c:forEach var="prod" items="${listProductos}">
                            <option value="${prod.idProducto}" data-precio="${prod.precio}"
                                ${detalle.idProducto == prod.idProducto ? 'selected' : ''}>
                                ${prod.nombre} ($ ${prod.precio})
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label>Cantidad</label>
                    <input type="number" name="cantidad" id="cantidad" class="form-control" value="${detalle.cantidad}"
                           min="1" required onchange="calcularSubtotal()">
                </div>
                <div class="col-md-6 mb-3">
                    <label>Subtotal</label>
                    <input type="text" name="subtotal" id="subtotal" class="form-control"
                           value="${detalle.subtotal}" readonly>
                </div>
            </div>
            <button type="submit" class="btn btn-primary">Guardar Detalle</button>
            <a href="<%=request.getContextPath()%>/detallepedido" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>

    <script>
        function calcularSubtotal() {
            const select = document.querySelector('select[name="idProducto"]');
            const precio = select.selectedOptions[0]?.dataset.precio || 0;
            const cantidad = document.getElementById('cantidad').value || 0;
            document.getElementById('subtotal').value = (precio * cantidad).toFixed(2);
        }
        window.onload = calcularSubtotal;
    </script>
</body>
</html>