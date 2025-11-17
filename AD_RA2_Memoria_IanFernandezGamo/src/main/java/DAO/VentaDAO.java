package DAO;

import config.DatabaseConfigPool;
import model.Cliente;
import model.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VentaDAO {

    // Obtener todos las ventas
    public List<Venta> obtenerTodos() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM venta";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta ven = new Venta(
                        rs.getInt("id"),
                        rs.getInt("detalle_id")
                );
                lista.add(ven);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }


    // Obtener venta por ID
    public Optional<Venta> obtenerPorId(int id) {
        String sql = "SELECT * FROM venta WHERE id = ?";
        try (Connection conn = DatabaseConfigPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Venta ven = new Venta(
                            rs.getInt("id"),
                            rs.getInt("detalle_id")
                    );
                    return Optional.of(ven);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
}
