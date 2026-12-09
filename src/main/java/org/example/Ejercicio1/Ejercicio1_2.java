package org.example.Ejercicio1;
import java.sql.*;

public class Ejercicio1_2 {
    public static final String URL = "jdbc:h2:mem:tienda;MODE=MySQL;DB_CLOSE_DELAY=-1";
    public static final String USER = "sa";
    public static final String PASS = "";
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            generarBD(conn);
            int id1 = insertarProducto(conn, "Manzana", 0.99, 15);
            int id2 = insertarProducto(conn, "Agua", 1.23, 90);
            int id3 = insertarProducto(conn, "Papel", 0.99, 15);
            System.out.println("ID 1: " + id1);
            System.out.println("ID 2: " + id2);
            System.out.println("ID 3: " + id3);
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
    public static int insertarProducto(Connection conn, String nombre, double precio, int stock) {
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Productos (nombre, precio, stock) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, nombre);
            pstmt.setDouble(2, precio);
            pstmt.setInt(3, stock);
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public static void generarBD(Connection conn) {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE TABLE productos (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(100) NOT NULL, precio DECIMAL(10,2) NOT NULL, stock INT NOT NULL)");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}