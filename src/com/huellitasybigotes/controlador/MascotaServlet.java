package com.huellitasybigotes.controlador;

import com.huellitasybigotes.dao.MascotaDAO;
import com.huellitasybigotes.modelo.Mascota;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "MascotaServlet", urlPatterns = {"/MascotaServlet"})
public class MascotaServlet extends HttpServlet {

    private final MascotaDAO mascotaDAO = new MascotaDAO();

    // MÉTODO GET: Atiende consultas de listado y acciones por parámetros en URL
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                mascotaDAO.eliminarMascota(idEliminar);
                request.setAttribute("mensaje", "Registro de mascota eliminado correctamente.");
                listarYRedirigir(request, response);
                break;

            case "listar":
            default:
                listarYRedirigir(request, response);
                break;
        }
    }

    // MÉTODO POST: Procesa los parámetros enviados desde el formulario HTML
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("registrar".equals(accion)) {
            String nombre = request.getParameter("nombre");
            String especie = request.getParameter("especie");
            String raza = request.getParameter("raza");
            int edadMeses = Integer.parseInt(request.getParameter("edadMeses"));
            String estadoAdopcion = request.getParameter("estadoAdopcion");

            Mascota nuevaMascota = new Mascota(nombre, especie, raza, edadMeses, estadoAdopcion);
            boolean registrado = mascotaDAO.registrarMascota(nuevaMascota);

            if (registrado) {
                request.setAttribute("mensaje", "¡Mascota '" + nombre + "' registrada exitosamente!");
            } else {
                request.setAttribute("mensaje", "Error al registrar la mascota en la base de datos.");
            }
            listarYRedirigir(request, response);
        }
    }

    private void listarYRedirigir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Mascota> listaMascotas = mascotaDAO.listarMascotas();
        request.setAttribute("listaMascotas", listaMascotas);
        request.getRequestDispatcher("catalogo_mascotas.jsp").forward(request, response);
    }
}
