<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.tiendamoda.Producto" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de productos - Tienda de moda virtual</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body class="bg-light">

<div class="container mt-5">

    <h1 class="text-center mb-4">Gestión de productos</h1>

    <!-- FORMULARIO -->
    <div class="card shadow mb-4">
        <div class="card-body">
            <form action="productos" method="post">

                <div class="mb-3">
                    <label class="form-label">Nombre del producto:</label>
                    <input type="text" class="form-control" name="nombre" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Precio:</label>
                    <input type="number" class="form-control" step="0.01" name="precio" required>
                </div>

                <button type="submit" class="btn btn-primary">Guardar producto</button>

            </form>
        </div>
    </div>

    <h2 class="mb-3">Listado de productos</h2>

    <div class="table-responsive">
        <table class="table table-striped table-hover table-bordered">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Precio</th>
                </tr>
            </thead>
            <tbody>
            <%
                List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");
                if (lista != null) {
                    for (Producto p : lista) {
            %>
                <tr>
                    <td><%= p.getIdProducto() %></td>
                    <td><%= p.getNombre() %></td>
                    <td>$ <%= p.getPrecio() %></td>
                </tr>
            <%
                    }
                }
            %>
            </tbody>
        </table>
    </div>

    <a href="index.jsp" class="btn btn-secondary mt-3">Volver al inicio</a>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
