package app.Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 * Clase de servicio para gestionar operaciones relacionadas con equipos en la
 * aplicación. Proporciona métodos para recuperar y mostrar información de la
 * clasificación de usuarios desde una base de datos MySQL.
 */
public class EquipoService {
    /** La conexión a la base de datos utilizada para ejecutar consultas. */
    public static Connection conexion;

    /**
     * Recupera y muestra la clasificación de usuarios ordenada por puntos de mayor
     * a menor en un JTextArea. La clasificación incluye el nombre del usuario,
     * puntos, nombre del jugador, patrocinador y entrenador. Si no se encuentran
     * usuarios o ocurre un error, se muestra un mensaje apropiado.
     *
     * @param conn    la conexión a la base de datos utilizada para ejecutar la
     *                consulta
     * @param txtArea el JTextArea donde se mostrará la clasificación de usuarios
     * @throws SQLException si ocurre un error al ejecutar la consulta SQL
     */
    public static void clasificacionUsuarios(Connection conn, JTextArea txtArea) {
        if (conn == null) {
            JOptionPane.showConfirmDialog(null, "Error en la conexión con la base de datos", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Mostrar la clasificación ordenada por puntos de mayor a menor
        String query = "    SELECT \r\n" + "        nombre_usuario AS 'Usuario',\r\n"
                + "        puntos AS 'Puntos',\r\n" + "        concat(j.nombre, ' ', j.apellidos)   AS 'Jugador',\r\n"
                + "        p.nombre AS 'Patrocinador',\r\n" + "        e.nombre AS 'Entrenador'\r\n"
                + "    FROM equipo_puntos ep\r\n" + "    JOIN equipo_usuario eu ON ep.id_usuario = eu.id_usuario\r\n"
                + "    JOIN patrocinador p ON eu.id_patrocinador = p.id_patrocinador\r\n"
                + "    JOIN jugador j ON eu.id_jugador = j.id_jugador\r\n"
                + "    JOIN entrenador e ON eu.id_entrenador = e.id_entrenador\r\n"
                + "    ORDER BY puntos DESC, nombre_usuario ASC;";
        StringBuilder clasificacionUsuario = new StringBuilder("Clasificación usuarios\n\n");
        try (Statement comandoClasificacion = conn.createStatement()) {
            ResultSet rs = comandoClasificacion.executeQuery(query);
            boolean hayUsuarios = false;
            while (rs.next()) {
                hayUsuarios = true;
                clasificacionUsuario.append("\n\n---------------------------\n\n").append("Usuario: ")
                        .append(rs.getString(1)).append("\nPuntos: ").append(rs.getInt(2)).append("\nJugador: ")
                        .append(rs.getString(3)).append("\nPatrocinador: ").append(rs.getString(4))
                        .append("\nEntrenador: ").append(rs.getString(5));
            }
            if (!hayUsuarios) {
                JOptionPane.showMessageDialog(null, "Error, no existen jugadores", "No hay jugadores",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                txtArea.setText(clasificacionUsuario.toString());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar la clasificación", e.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Elimina el equipo asociado a un usuario específico de la base de datos.
     *
     * @param conn      La conexión a la base de datos utilizada para ejecutar la
     *                  consulta. No debe ser nula.
     * @param idUsuario El identificador del usuario cuyo equipo se desea eliminar.
     * @throws SQLException Si ocurre un error de acceso a la base de datos o falla
     *                      la ejecución de la consulta.
     */
    public static void borrarEquipoUsuario(Connection conn, int idUsuario) throws SQLException {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Error en la conexión con la base de datos.", "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "DELETE FROM equipo_usuario WHERE id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idUsuario);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                JOptionPane.showMessageDialog(null, "Error, no se ha encontrado el equipo de este usuario", "Error",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Se ha eliminado el equipo del usuario", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}
