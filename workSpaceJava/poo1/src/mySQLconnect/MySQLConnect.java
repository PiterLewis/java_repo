package mySQLconnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class MySQLConnect {  // Renombramos la clase
    public static void main(String[] args) {
        // Datos de conexión
        String url = "jdbc:mysql://10.1.204.151:3306/Universidad"; // Asegúrate de que el puerto y la BD sean correctos
        String user = "remotoSanti";
        String password = "xhantiago2005";

        Connection conn = null;

        try {
            // Cargar el driver de MySQL (no es obligatorio en versiones modernas)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conectar con MySQL
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Conexión exitosa a MySQL en Ubuntu!");

            // Consulta de prueba
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("ID") + ", Nombre: " + rs.getString("name"));
            }

        } catch (SQLException ex) {
            System.out.println("❌ Error de conexión:");
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver MySQL no encontrado: " + e.getMessage());
        } finally {
            // Cerrar conexión
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
