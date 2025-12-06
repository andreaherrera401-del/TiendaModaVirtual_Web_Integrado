<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>



<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${producto != null ? "Editar" : "Nuevo"} Producto</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2>${producto != null ? "Editar" : "Nuevo"} Producto</h2>
    <form action="${producto != null ? 'update' : 'insert'}" method="post" class="mt-4">
        <c:if test="${producto != null}">
            <input type="hidden" name="id" value="${producto.idProducto}">
        </c:if>
        <div class="row g-3">
            <div class="col-md-6"><label>Nombre</label><input type="text" name="nombre" class="form-control" value="${producto.nombre}" required></div>
            <div class="col-md-6"><label>Categoría</label>
                <select name="categoria" class="form-select" required>
                    <option value="">-- Seleccionar --</option>
                    <option value="Camisetas" ${producto.categoria == 'Camisetas' ? 'selected' : ''}>Camisetas</option>
                    <option value="Pantalones" ${producto.categoria == 'Pantalones' ? 'selected' : ''}>Pantalones</option>
                    <option value="Zapatos" ${producto.categoria == 'Zapatos' ? 'selected' : ''}>Zapatos</option>
                </select>
            </div>
            <div class="col-12"><label>Descripción</label><textarea name="descripcion" class="form-control" rows="3">${producto.descripcion}</textarea></div>
            <div class="col-md-6"><label>Precio</label><input type="number" step="0.01" name="precio" class="form-control" value="${producto.precio}" required></div>
            <div class="col-md-6"><label>Stock</label><input type="number" name="stock" class="form-control" value="${producto.stock}" required></div>
        </div>
        <div class="mt-4">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="<%=request.getContextPath()%>/producto" class="btn btn-secondary ms-2">Cancelar</a>
        </div>
    </form>
</div>
</body>
</html>