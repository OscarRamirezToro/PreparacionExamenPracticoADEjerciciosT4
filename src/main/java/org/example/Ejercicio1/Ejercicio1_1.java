package org.example.Ejercicio1;

import java.sql.*;

public class Ejercicio1_1 {
    static void main() {
        try (Connection conn = DriverManager.getConnection("jdbc:h2:mem:tienda;MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", ""); Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE TABLE productos (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(100) NOT NULL, precio DECIMAL(10,2) NOT NULL, stock INT NOT NULL)");
            System.out.println(conn.getMetaData().getDatabaseProductName());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}