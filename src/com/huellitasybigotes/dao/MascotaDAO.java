package com.huellitasybigotes.dao;

import com.huellitasybigotes.config.ConexionBD;
import com.huellitasybigotes.modelo.Mascota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    // 1. INSERCIÓN (Create) - Registrar nueva mascota rescatada
    public boolean registrarMascota(Mascota mascota) {
        String sql = "INSERT INTO mascotas (nombre, especie, raza, edad_meses, estado_adopcion) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdadMeses());
            ps.setString(5, mascota.getEstadoAdopcion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar la mascota: " + e.getMessage());
            return false;
        }
    }

    // 2. CONSULTA (Read) - Listar catálogo de mascotas en adopción
    public List<Mascota> listarMascotas() {
        List<Mascota> listaMascotas = new ArrayList<>();
        String sql = "SELECT id_mascota, nombre, especie, raza, edad_meses, estado_adopcion FROM mascotas";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Mascota mascota = new Mascota(
                    rs.getInt("id_mascota"),
                    rs.getString("nombre"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getInt("edad_meses"),
                    rs.getString("estado_adopcion")
                );
                listaMascotas.add(mascota);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar mascotas: " + e.getMessage());
        }
        return listaMascotas;
    }

    // 3. ACTUALIZACIÓN (Update) - Actualizar datos o estado de adopción de la mascota
    public boolean actualizarMascota(Mascota mascota) {
        String sql = "UPDATE mascotas SET nombre = ?, especie = ?, raza = ?, edad_meses = ?, estado_adopcion = ? WHERE id_mascota = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdadMeses());
            ps.setString(5, mascota.getEstadoAdopcion());
            ps.setInt(6, mascota.getIdMascota());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar mascota: " + e.getMessage());
            return false;
        }
    }

    // 4. ELIMINACIÓN (Delete) - Eliminar registro de mascota por ID
    public boolean eliminarMascota(int idMascota) {
        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMascota);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar mascota: " + e.getMessage());
            return false;
        }
    }
}
