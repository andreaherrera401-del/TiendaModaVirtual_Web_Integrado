<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Login - Tienda Moda</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-primary">
<div class="container">
    <div class="row justify-content-center align-items-center min-vh-100">
        <div class="col-md-4">
            <div class="card shadow">
                <div class="card-body p-5">
                    <h3 class="text-center mb-4 text-primary fw-bold">Iniciar Sesión</h3>
                    <% if (request.getAttribute("error") != null) { %>
                        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                    <% } %>
                    <form action="<%= request.getContextPath() %>/login" method="post">
                        <div class="mb-3">
                            <input type="email" name="correo" class="form-control form-control-lg" placeholder="Correo" required>
                        </div>
                        <div class="mb-4">
                            <input type="password" name="contrasena" class="form-control form-control-lg" placeholder="Contraseña" required>
                        </div>
                        <button type="submit" class="btn btn-primary w-100 btn-lg">Entrar</button>
                    </form>
                    <hr>
                    <p class="text-center text-muted small">
                        <strong>admin@tienda.com</strong> / 1234<br>
                        <strong>user@tienda.com</strong> / 1234
                    </p>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>