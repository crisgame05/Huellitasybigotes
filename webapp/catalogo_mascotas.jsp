<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.huellitasybigotes.modelo.Mascota"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Huellitas y Bigotes - Catálogo JSP</title>
    <link rel="stylesheet" href="estilos.css">
</head>
<body>
    <header>
        <h1>Catálogo de Mascotas en Adopción - Huellitas y Bigotes</h1>
        <a href="registro_mascota.html">+ Registrar Nueva Mascota</a>
    </header>

    <main>
        <%-- Elemento JSP: Expresión y Scriptlet para mostrar mensajes de confirmación --%>
        <%
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) {
        %>
            <div class="alerta"><%= mensaje %></div>
        <%
            }
        %>

        <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Especie</th>
                    <th>Raza</th>
                    <th>Edad (Meses)</th>
                    <th>Estado</th>
                    <th>Acción (GET)</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Mascota> mascotas = (List<Mascota>) request.getAttribute("listaMascotas");
                    if (mascotas != null && !mascotas.isEmpty()) {
                        for (Mascota m : mascotas) {
                %>
                <tr>
                    <td><%= m.getIdMascota() %></td>
                    <td><%= m.getNombre() %></td>
                    <td><%= m.getEspecie() %></td>
                    <td><%= m.getRaza() %></td>
                    <td><%= m.getEdadMeses() %></td>
                    <td><%= m.getEstadoAdopcion() %></td>
                    <td>
                        <a href="MascotaServlet?accion=eliminar&id=<%= m.getIdMascota() %>">Eliminar</a>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="7">No hay mascotas registradas actualmente.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </main>
</body>
</html>
