package conexionBd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Variables de configuración phpMyAdmin (estilo camelCase)
    private final String urlConexion = "jdbc:mysql://localhost:3306/comidas_rapidas_maria_auxiliadora";
    private final String usuarioBd = "root";
    private final String passwordBd = ""; // Vacío por defecto en XAMPP

    // Método para abrir el canal de comunicación
    public Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // Intentamos establecer el enlace con la base de datos
            conexion = DriverManager.getConnection(urlConexion, usuarioBd, passwordBd);
            System.out.println("SISTEMA: ¡Conexión establecida con éxito con phpMyAdmin!");
        } catch (SQLException e) {
            System.out.println("SISTEMA ERROR: Hubo un problema al conectar.");
            e.printStackTrace();
        }
        return conexion;
    }
}