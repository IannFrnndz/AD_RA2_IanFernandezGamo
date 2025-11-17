package DAO;

import config.DatabaseConfigPool;
import model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibroDAO {

    // Crear libro → devuelve ID generado
    public int crear(Libro libro) {
        String sql = "INSERT INTO libro (nombre, genero_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, libro.getNombre());
            ps.setInt(2, libro.getGenero_id());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Obtener todos los libros
    public List<Libro> obtenerTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Libro lib = new Libro(
                        rs.getInt("id"),
                        rs.getInt("genero_id"),
                        rs.getString("nombre")
                );
                lista.add(lib);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Obtener libro por ID
    public Optional<Libro> obtenerPorId(int id) {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Libro lib = new Libro(
                            rs.getInt("id"),
                            rs.getInt("genero_id"),
                            rs.getString("nombre")
                    );
                    return Optional.of(lib);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    // Actualizar libro → devuelve boolean
    public boolean actualizar(Libro libro) {
        String sql = "UPDATE libro SET nombre = ?, genero_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, libro.getNombre());
            ps.setInt(2, libro.getGenero_id());
            ps.setInt(3, libro.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Eliminar libro → devuelve boolean
    public boolean eliminar(int id) {
        String sql = "DELETE FROM libro WHERE id = ?";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
