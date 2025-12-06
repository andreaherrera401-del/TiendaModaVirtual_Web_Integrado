<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="productos">Tienda Moda Virtual</a>

        <div class="navbar-nav ms-auto">
            <span class="navbar-text me-4">
                Bienvenido, <strong>${sessionScope.usuario.nombre}</strong> (${sessionScope.usuario.rol})
            </span>

            <c:choose>
                <c:when test="${sessionScope.usuario.rol == 'admin'}">
                    <a class="nav-link" href="gestion-usuarios.jsp">Gestión Usuarios</a>
                </c:when>
            </c:choose>

            <a class="nav-link" href="productos">Productos</a>
            <a class="nav-link text-danger" href="auth?action=logout">Cerrar sesión</a>
        </div>
    </div>
</nav>