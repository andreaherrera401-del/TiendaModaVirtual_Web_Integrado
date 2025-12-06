<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${sessionScope.user == null}"><c:redirect url="/login.jsp"/></c:if>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${usuario != null ? "Editar" : "Nuevo"} Usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2>${usuario != null ? "Editar" : "Crear"} Usuario</h2>
        <form action="${usuario != null ? 'update' : 'insert'}" method="post">
            <c:if test="${usuario != null}">
                <input type="hidden" name="id" value="${usuario.idUsuario}">
            </c:if>
            <div class="mb-3">
                <label>Nombre</label>
                <input type="text" name="nombre" class="form-control" value="${usuario.nombre}" required>
            </div>
            <div class="mb-3">
                <label>Correo</label>
                <input type="email" name="correo" class="form-control" value="${usuario.correo}" required>
            </div>
            <div class="mb-3">
                <label>Contraseña</label>
                <input type="password" name="contrasena" class="form-control"
                       ${usuario == null ? 'required' : 'placeholder="Dejar vacío para no cambiar"'}>
            </div>
            <div class="mb-3">
                <label>Rol</label>
                <select name="rol" class="form-select" required>
                    <option value="admin" ${usuario.rol == 'admin' ? 'selected' : ''}>Administrador</option>
                    <option value="usuario" ${usuario.rol == 'usuario' ? 'selected' : ''}>Usuario Normal</option>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Guardar Usuario</button>
            <a href="<%=request.getContextPath()%>/usuario" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
</body>
</html>