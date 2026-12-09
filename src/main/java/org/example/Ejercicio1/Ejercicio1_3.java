package org.example.Ejercicio1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio1_3 {
    public static final String URL = "jdbc:h2:mem:tienda;MODE=MySQL;DB_CLOSE_DELAY=-1";
    public static final String USER = "sa";
    public static final String PASS = "";
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            generarBD(conn);
            Ejercicio1_2.insertarProducto(conn, "Manzana", 0.99, 15);
            Ejercicio1_2.insertarProducto(conn, "Agua", 1.23, 90);
            Ejercicio1_2.insertarProducto(conn, "Papel", 0.99, 15);
            List<Producto> busqueda = buscarPorPrecioMaximo(conn, 1.00);
            busqueda.forEach(System.out::println);
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static List<Producto> buscarPorPrecioMaximo(Connection conn, double precioMax) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, precio, stock FROM Productos WHERE precio <= ?")) {
            ps.setDouble(1, precioMax);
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

    public static void generarBD(Connection conn) {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE TABLE productos (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(100) NOT NULL, precio DECIMAL(10,2) NOT NULL, stock INT NOT NULL)");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}