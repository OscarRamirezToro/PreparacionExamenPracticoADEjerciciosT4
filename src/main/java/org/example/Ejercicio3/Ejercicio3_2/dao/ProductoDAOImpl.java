package org.example.Ejercicio3.Ejercicio3_2.dao;

import org.example.Ejercicio3.Ejercicio3_2.models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductoDAOImpl implements ProductoDAO {

    private Connection conn;

    public ProductoDAOImpl(Connection conn) {
        this.conn = conn;
    }

    private Producto mapRow(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt("stock")
        );
    }

    @Override
    public Producto save(Producto p) {
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Productos (nombre, precio, stock) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, p.getNombre());
            pstmt.setDouble(2, p.getPrecio());
            pstmt.setInt(3, p.getStock());
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    p.setId(keys.getInt(1));
                    return p;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar producto", e);
        }
        throw new RuntimeException("Error al guardar producto");
    }

    @Override
    public Optional<Producto> findById(int id) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, precio, stock FROM Productos WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Error al buscar producto por ID", ex);
        }
    }

    @Override
    public List<Producto> findAll() {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, precio, stock FROM Productos")) {
            List<Producto> resultados = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultados.add(mapRow(rs));
                }
            }
            return resultados;
        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar productos", ex);
        }
    }

    @Override
    public boolean update(Producto p) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE Productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?")) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new RuntimeException("Error al actualizar productos", ex);
        }
    }

    @Override
    public boolean delete(int id) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Productos WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new RuntimeException("Error al eliminar producto", ex);
        }
    }
}