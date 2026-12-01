<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="entidades.Sucursal"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro de sucursales</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body style="background-color: #f5f6f7;">

<div class="container mt-5">
    <h2 class="text-center mb-4">Sucursales Bembos</h2>

    <div class="row">

        <!-- FORMULARIO -->
        <div class="col-md-4">
            <div class="card p-4 shadow-sm">
                <h4 class="mb-3">Registrar sucursal</h4>

                <%
                    String mensaje = (String) request.getAttribute("mensaje");
                    if (mensaje != null) {
                %>
                    <div class="alert alert-info"><%= mensaje %></div>
                <%
                    }
                %>

                <form method="post"
                      action="${pageContext.request.contextPath}/SucursalServlet">

                    <div class="mb-3">
                        <label class="form-label">Nombre</label>
                        <input name="nombre" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Región</label>
                        <input name="region" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Provincia</label>
                        <input name="provincia" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Distrito</label>
                        <input name="distrito" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Dirección</label>
                        <input name="direccion" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Gerente</label>
                        <input name="gerente" type="text" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">DNI del gerente</label>
                        <input name="dniGerente" type="text" class="form-control"
                               maxlength="8" pattern="[0-9]{8}" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Estado</label>
                        <select name="estado" class="form-select" required>
                            <option value="">Selecciona un estado</option>
                            <option value="true">Abierto</option>
                            <option value="false">Cerrado</option>
                        </select>
                    </div>

                    <button type="submit" class="btn btn-primary">Registrar</button>
                    <button type="submit" formmethod="get" class="btn btn-warning">
                        Listar
                    </button>
                </form>
            </div>
        </div>

 
        <div class="col-md-8">
            <div class="card p-4 shadow-sm">
                <h4 class="mb-3">Sucursales registradas</h4>

                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead class="table-light">
                            <tr>
                                <th>Id</th>
                                <th>Nombre</th>
                                <th>Región</th>
                                <th>Provincia</th>
                                <th>Distrito</th>
                                <th>Dirección</th>
                                <th>Fecha</th>
                                <th>Gerente</th>
                                <th>DNI</th>
                                <th>Estado</th>
                            </tr>
                        </thead>

                        <tbody>
                            <%
                                List<Sucursal> lista =
                                    (List<Sucursal>) request.getAttribute("sucursales");

                                if (lista != null) {
                                    for (Sucursal s : lista) {
                            %>
                                <tr>
                                    <td><%= s.getId() %></td>
                                    <td><%= s.getNombre() %></td>
                                    <td><%= s.getRegion() %></td>
                                    <td><%= s.getProvincia() %></td>
                                    <td><%= s.getDistrito() %></td>
                                    <td><%= s.getDireccion() %></td>
                                    <td><%= s.getFechaRegistro() %></td>
                                    <td><%= s.getGerente() %></td>
                                    <td><%= s.getDniGerente() %></td>
                                    <td><%= s.isEstado() ? "Abierto" : "Cerrado" %></td>
                                </tr>
                            <%
                                    }
                                }
                            %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

    </div>
</div>

</body>
</html>