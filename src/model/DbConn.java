package model;

import java.sql.Connection;
import java.sql.DriverManager; 
import java.sql.SQLException;

public class DbConn {

    private static Connection connection = null;
    private static final String URL = "jdbc:sqlite:ruta/a/tu/base_de_datos.sqlite";

        private DbConn() {}


    //Metodo para obtener la conexion
     public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(URL);
                System.out.println("Conexión establecida.");
            } catch (SQLException e) {
                System.out.println("Error al conectar: " + e.getMessage());
                throw e; // Relanza la excepción para manejo externo
            }
        }
        return connection;
    }

    //Metodo para cerrar la conexion
     public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }

}
