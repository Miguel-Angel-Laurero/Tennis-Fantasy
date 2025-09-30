package app;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


import app.Clases.UsuarioService;
import app.Interfaz.VentanaLogin;


public class MainApp {
    public static void main(String[] args) {
        // Crear un objeto de UsuarioService
        UsuarioService uService = new UsuarioService();


        uService.EstablecerConexion();


        // Lanzar la ventana de login
        new VentanaLogin();
    }
}





