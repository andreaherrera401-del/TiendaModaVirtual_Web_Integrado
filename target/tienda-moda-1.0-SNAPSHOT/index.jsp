<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Tienda Moda</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
        }
        .card-btn {
            transition: all 0.3s ease;
            height: 120px;
        }
        .card-btn:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 30px rgba(0,0,0,0.3) !important;
        }
    </style>
</head>
<body>

<div class="container py-5">
    <div class="text-center mb-5">
        <h1 class="display-4 text-white fw-bold">
            Bienvenido, ${sessionScope.user.nombre}!
        </h1>
        <p class="lead text-white">
            Rol: <strong class="text-warning">${sessionScope.user.rol}</strong>
        </p>
    </div>

    <div class="row g-4 justify-content-center">
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/cliente" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-people-fill" style="font-size: 3rem; color: #0d6efd;"></i>
                    <h4 class="mt-3">Clientes</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/producto" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-box-seam-fill" style="font-size: 3rem; color: #198754;"></i>
                    <h4 class="mt-3">Productos</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/pedido" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-cart-fill" style="font-size: 3rem; color: #ffc107;"></i>
                    <h4 class="mt-3">Pedidos</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/detallepedido" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-list-check" style="font-size: 3rem; color: #0dcaf0;"></i>
                    <h4 class="mt-3">Detalles</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/envio" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-truck" style="font-size: 3rem; color: #dc3545;"></i>
                    <h4 class="mt-3">Envíos</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/pago" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-credit-card-fill" style="font-size: 3rem; color: #6f42c1;"></i>
                    <h4 class="mt-3">Pagos</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/carrito" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-basket-fill" style="font-size: 3rem; color: #fd7e14;"></i>
                    <h4 class="mt-3">Carritos</h4>
                </div>
            </a>
        </div>
        <div class="col-md-3">
            <a href="<%=request.getContextPath()%>/usuario" class="text-decoration-none">
                <div class="card bg-white text-dark text-center p-4 card-btn shadow-lg">
                    <i class="bi bi-person-gear" style="font-size: 3rem; color: #212529;"></i>
                    <h4 class="mt-3">Usuarios</h4>
                </div>
            </a>
        </div>
    </div>

    <div class="text-center mt-5">
        <a href="<%=request.getContextPath()%>/logout" class="btn btn-danger btn-lg px-5">
            Cerrar Sesión
        </a>
    </div>
</div>

</body>
</html>