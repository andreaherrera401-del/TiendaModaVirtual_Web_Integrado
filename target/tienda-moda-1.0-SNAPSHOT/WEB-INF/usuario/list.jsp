<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de Usuarios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">


    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="text-primary">
                Gestión de Usuarios
            </h2>
            <a href="<%=request.getContextPath()%>/usuario/new" class="btn btn-success">
                Nuevo Usuario
            </a>
        </div>

        <c:if test="${not empty listUsuario}">
            <div class="table-responsive">
                <table class="table table-striped table-hover align-middle">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Correo</th>
                            <th>Rol</th>
                            <th class="text-center">Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="u" items="${listUsuario}">
                            <tr>
                                <td>${u.idUsuario}</td>
                                <td><strong>${u.nombre}</strong></td>
                                <td>${u.correo}</td>
                                <td>
                                    <span class="badge ${u.rol == 'ADMIN' ? 'bg-danger' : 'bg-primary'}">
                                        ${u.rol}
                                    </span>
                                </td>

                                <td class="text-center">
                                    <a href="<%=request.getContextPath()%>/usuario/edit?id=${u.idUsuario}"
                                       class="btn btn-primary btn-sm" title="Editar">
                                        Editar
                                    </a>
                                    <a href="<%=request.getContextPath()%>/usuario/delete?id=${u.idUsuario}"
                                       class="btn btn-danger btn-sm" title="Eliminar"
                                       onclick="return confirm('¿Seguro que deseas eliminar este usuario?')">
                                        Eliminar
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>

        <c:if test="${empty listUsuario}">
            <div class="alert alert-info text-center">
                No hay usuarios registrados en el sistema.
            </div>
        </c:if>

        <a href="<%=request.getContextPath()%>/index.jsp" class="btn btn-secondary">Volver</a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>