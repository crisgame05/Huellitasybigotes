package com.huellitasybigotes.vista;

import com.huellitasybigotes.dao.MascotaDAO;
import com.huellitasybigotes.modelo.Mascota;

public class Principal {
    public static void main(String[] args) {
        MascotaDAO mascotaDAO = new MascotaDAO();

        // 1. Prueba de Inserción
        Mascota nuevaMascota = new Mascota("Bigotes", "Gato", "Criollo", 8, "Disponible");
        if (mascotaDAO.registrarMascota(nuevaMascota)) {
            System.out.println("Mascota registrada exitosamente en Huellitas y Bigotes.");
        }

        // 2. Prueba de Consulta
        System.out.println("--- Catálogo de Mascotas en Adopción ---");
        for (Mascota m : mascotaDAO.listarMascotas()) {
            System.out.println(m);
        }

        // 3. Prueba de Actualización (Cambio de estado a Adoptado para ID 1)
        Mascota mascotaAdoptada = new Mascota(1, "Bigotes", "Gato", "Criollo", 8, "Adoptado");
        if (mascotaDAO.actualizarMascota(mascotaAdoptada)) {
            System.out.println("Estado de adopción actualizado exitosamente.");
        }

        // 4. Prueba de Eliminación (ID 1)
        if (mascotaDAO.eliminarMascota(1)) {
            System.out.println("Registro de mascota eliminado exitosamente.");
        }
    }
}

