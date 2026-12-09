package org.example.Ejercicio2;

import org.example.Ejercicio1.Ejercicio1_2;
import org.example.Ejercicio1.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio2_1 {
    public static final String URL = "jdbc:h2:mem:tienda;MODE=MySQL;DB_CLOSE_DELAY=-1";
    public static final String USER = "sa";
    public static final String PASS = "";
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            Ejercicio1_2.generarBD(conn);
            Ejercicio1_2.insertarProducto(conn, "Estuche", 9.99, 19);
            Ejercicio1_2.insertarProducto(conn, "Carpeta", 5.99, 25);
            int actualizacion = actualizarStock(conn, 1, 21);
            if (actualizacion == 0) {
                System.out.println("ERROR: El id no existe.");
            }
            eliminarProducto(conn, 2);
            List<Producto> productos = buscar(conn);
            System.out.println(productos);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public static int actualizarStock(Connection conn, int idProducto, int nuevoStock) {
        int resultadoActualizacion = 0;
        try (PreparedStatement ps = conn.prepareStatement("UPDATE productos SET stock = ? WHERE id = ?")) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);
            resultadoActualizacion = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return resultadoActualizacion;
    }

    public static boolean eliminarProducto(Connection conn, int idProducto) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM productos WHERE id = ?")) {
            ps.setInt(1, idProducto);
            int filasDevueltas = ps.executeUpdate();
            if (filasDevueltas > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public static List<Producto> buscar(Connection conn) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, precio, stock FROM Productos")) {
            List<Producto> resultados = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = (rs.getInt("id"));
                    String nombre = (rs.getString("nombre"));
                    double precio = (rs.getDouble("precio"));
                    int stock = (rs.getInt("stock"));
                    resultados.add(new Producto(id, nombre, precio, stock));
                }
                return resultados;
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        return List.of();
    }
}