/**
 * La clase {@code JugadorService} proporciona métodos para interactuar con la base de datos
 * y gestionar la información de los jugadores. Incluye funcionalidades para mostrar la lista
 * de jugadores y los resultados de torneos en un componente {@code JTextArea}.
 */
package app.Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import app.MySQLConnection;

/**
 * Clase de servicio para gestionar operaciones relacionadas con los jugadores en la base de datos.
 */
public class JugadorService {

    /** Conexión a la base de datos. */
    public static Connection conexion;

    /**
     * Muestra la lista de todos los jugadores almacenados en la base de datos en un {@code JTextArea}.
     *
     * @param conn    La conexión a la base de datos.
     * @param txtArea El componente {@code JTextArea} donde se mostrará la lista de jugadores.
     */
    public static void mostrarJugadores(Connection conn, JTextArea txtArea) {
        if (conn == null) {
            JOptionPane.showConfirmDialog(null, "Error en la conexión con la base de datos", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        String query = "SELECT * FROM jugador";
        StringBuilder mensajeMostrarJugador = new StringBuilder("Lista de jugadores:\n\n");
        try (Statement comandoJugador = conn.createStatement()) {
            ResultSet resultado = comandoJugador.executeQuery(query);
            boolean hayJugadores = false;
            while (resultado.next()) {
                hayJugadores = true;
                mensajeMostrarJugador.append("\n------------------------------------\n\n")
                        .append("ID_Jugador: ").append(resultado.getInt(1))
                        .append("\nNombre: ").append(resultado.getString(2))
                        .append("\nGénero: ").append(resultado.getString(3))
                        .append("\nApellidos: ").append(resultado.getString(4))
                        .append("\nNacionalidad: ").append(resultado.getString(5))
                        .append("\nID Trofeos: ").append(resultado.getInt(6))
                        .append("\nID Precio: ").append(resultado.getInt(7)).append(" €");
            }
            if (!hayJugadores) {
                JOptionPane.showMessageDialog(null, "Error, no existen jugadores", "No hay jugadores",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                txtArea.setText(mensajeMostrarJugador.toString());
            }
        } catch (Exception e) {
            // TODO: Manejar la excepción adecuadamente
        }
    }

    /**
     * Muestra los resultados de un torneo específico en un {@code JTextArea}, incluyendo
     * el nombre del torneo, los nombres de los jugadores y los partidos ganados, ordenados
     * por número de victorias en orden descendente.
     *
     * @param conn     La conexión a la base de datos.
     * @param id_torneo El identificador del torneo cuyos resultados se desean mostrar.
     * @param txtArea  El componente {@code JTextArea} donde se mostrarán los resultados.
     */
    public static void mostrarResultados(Connection conn, int id_torneo, JTextArea txtArea) {
        if (conn == null) {
            JOptionPane.showConfirmDialog(null, "Error en la conexión con la base de datos", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        String query = "SELECT concat(j.nombre, \" \",j.apellidos) AS NOMBRE, jt.partidos_ganados AS VICTORIAS, t.nombre AS NOMBRE_TORNEO\r\n"
                + "FROM jugador j\r\n" 
                + "JOIN jugador_torneo jt ON j.id_jugador = jt.id_jugador\r\n"
                + "JOIN torneo t ON jt.id_torneo = t.id_torneo\r\n" 
                + "WHERE jt.id_torneo = ? \r\n"
                + "ORDER BY jt.partidos_ganados desc;";
        StringBuilder clasificacionJugador = new StringBuilder("Clasificación jugadores - ");
        try (PreparedStatement comandoJugador = conn.prepareStatement(query)) {
            comandoJugador.setInt(1, id_torneo);
            ResultSet resultado = comandoJugador.executeQuery();
            boolean hayJugadores = false;
            if (resultado.next()) {
                clasificacionJugador.append(resultado.getString(3)).append("\n\n");
            }
            while (resultado.next()) {
                hayJugadores = true;
                clasificacionJugador.append("\n-----------------------\n")
                        .append("Nombre jugador: ").append(resultado.getString(1))
                        .append("\nPartidos ganados: ").append(resultado.getInt(2));
            }
            if (!hayJugadores) {
                JOptionPane.showMessageDialog(null, "Error, no existen jugadores", "No hay jugadores",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                txtArea.setText(clasificacionJugador.toString());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar jugadores", e.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}