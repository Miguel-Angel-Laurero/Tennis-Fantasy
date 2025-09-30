package app;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 * Clase que gestiona la conexión a una base de datos MySQL para la aplicación
 * TennisFantasy. Proporciona un método para establecer una conexión utilizando
 * JDBC.
 */
public class MySQLConnection {


    /**
     * Establece una conexión con la base de datos MySQL.
     *
     * @return la conexión establecida a la base de datos
     */
    public Connection mySQLConnect() {
        // Configuración de los datos de conexión
        String url = "jdbc:mysql://localhost:3306/tennisFantasy";
        String usuario = "root";
        String password = "";
        Connection conexion = null;


        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");


            // Establecer la conexión
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexión exitosa a la base de datos");


        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver de MySQL");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos");
            e.printStackTrace();
        }


        return conexion;
    }
}

