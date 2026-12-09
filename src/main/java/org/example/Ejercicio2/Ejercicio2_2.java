package org.example.Ejercicio2;

import org.example.Ejercicio1.Ejercicio1_2;
import org.example.Ejercicio1.Producto;

import java.sql.*;
import java.util.List;

public class Ejercicio2_2 {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:tienda;MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", ""); Statement st = conn.createStatement()) {
            Ejercicio1_2.generarBD(conn);
            Ejercicio1_2.insertarProducto(conn, "Botellas de agua", 2.99, 15);
            Ejercicio1_2.insertarProducto(conn, "Juego de cartas", 3.49, 20);
            st.executeUpdate("CREATE TABLE pedidos (id INT PRIMARY KEY AUTO_INCREMENT, producto_id INT, cantidad INT, FOREIGN KEY (producto_id) REFERENCES productos(id))");
            registrarVenta(conn, 1, 50);
            registrarVenta(conn, 2, 5);
            List<Producto> productos = Ejercicio2_1.buscar(conn);
            System.out.println(productos);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void registrarVenta(Connection conn, int idProducto, int cantidad) throws SQLException {
        conn.setAutoCommit(false);
        try (PreparedStatement restarCantidad = conn.prepareStatement("UPDATE productos SET stock = stock - ? WHERE id = ? AND stock >= ?"); PreparedStatement insertarRegistro = conn.prepareStatement("INSERT INTO pedidos (producto_id, cantidad) VALUES (?, ?)")) {
            restarCantidad.setInt(1, cantidad);
            restarCantidad.setInt(2, idProducto);
            restarCantidad.setInt(3, cantidad);
            int filas = restarCantidad.executeUpdate();
            if (filas == 0) {
                throw new SQLException("Stock insuficiente");
            }
            insertarRegistro.setInt(1, idProducto);
            insertarRegistro.setInt(2, cantidad);
            insertarRegistro.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            System.out.println(e.getMessage());
        } finally {
            conn.setAutoCommit(true);
        }
    }
}