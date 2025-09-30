package app.Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 * Clase que gestiona las operaciones relacionadas con los torneos en la base de
 * datos de TennisFantasy.
 */
public class TorneoService {
	/**
 	* Obtiene la lista de torneos registrados en la base de datos.
 	*
 	* @param conn Conexión a la base de datos.
 	* @return Lista de arrays con los datos de los torneos [id, nombre, lugar,
 	*     	esGrandSlam, nRondas].
 	* @throws SQLException Si ocurre un error en la consulta.
 	*/
	public List<Object[]> obtenerTorneos(Connection conn) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}
    	String query = "SELECT id_torneo, nombre, lugar, es_Grand_Slam, n_rondas FROM torneo";
    	List<Object[]> torneos = new ArrayList<>();
    	try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
        	while (rs.next()) {
            	torneos.add(new Object[] { rs.getInt("id_torneo"), rs.getString("nombre"), rs.getString("lugar"),
                    	rs.getBoolean("es_Grand_Slam") ? "Sí" : "No", rs.getInt("n_rondas") });
        	}
        	return torneos;
    	}
	}

	/**
 	* Muestra la lista de torneos registrados en la base de datos en un cuadro de
 	* diálogo. (Alternativa a obtenerTorneos para mostrar directamente en
 	* JOptionPane)
 	*
 	* @param conn Conexión a la base de datos.
 	* @throws SQLException Si ocurre un error en la consulta.
 	*/
	public void mostrarTorneos(Connection conn, JTextArea txtArea) throws SQLException {
    	String query = "SELECT id_torneo, nombre, lugar, es_Grand_Slam, n_rondas FROM torneo";
    	StringBuilder mensaje = new StringBuilder("Lista de Torneos:\n\n");
    	try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
        	boolean hayTorneos = false;
        	while (rs.next()) {
            	hayTorneos = true;
            	mensaje.append("ID: ").append(rs.getInt("id_torneo")).append("\nNombre: ")
                    	.append(rs.getString("nombre")).append("\nLugar: ").append(rs.getString("lugar"))
                    	.append("\n¿Es Grand Slam?: ").append(rs.getBoolean("es_Grand_Slam") ? "Sí" : "No")
                    	.append("\nNúmero de rondas: ").append(rs.getInt("n_rondas"))
                    	.append("\n----------------------------------------\n");
        	}
        	if (!hayTorneos) {
            	JOptionPane.showMessageDialog(null, "No hay torneos registrados.", "Sin Torneos",
                    	JOptionPane.WARNING_MESSAGE);
        	} else {
            	txtArea.setText(mensaje.toString());
        	}
    	}
	}

	/**
 	* Muestra la lista de torneos que son Grand Slam en un cuadro de diálogo.
 	*
 	* @param conn Conexión a la base de datos.
 	* @throws SQLException Si ocurre un error en la consulta.
 	*/
	public void mostrarTorneosGrandSlam(Connection conn, JTextArea txtArea) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}
    	String query = "SELECT id_torneo, nombre, lugar, n_rondas FROM torneo WHERE es_Grand_Slam = TRUE";
    	StringBuilder mensaje = new StringBuilder("Lista de Torneos Grand Slam:\n\n");
    	try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
        	boolean hayTorneos = false;
        	while (rs.next()) {

            	hayTorneos = true;
            	mensaje.append("ID: ").append(rs.getInt("id_torneo")).append("\nNombre: ")
                    	.append(rs.getString("nombre")).append("\nLugar: ").append(rs.getString("lugar"))
                    	.append("\nNúmero de rondas: ").append(rs.getInt("n_rondas"))
                    	.append("\n----------------------------------------\n");
        	}
        	if (!hayTorneos) {
            	JOptionPane.showMessageDialog(null, "No hay torneos Grand Slam registrados.", "Sin Torneos",
                    	JOptionPane.WARNING_MESSAGE);
        	} else {
            	txtArea.setText(mensaje.toString());
        	}
    	}
	}

	/**
 	* Muestra el número total de torneos registrados en la base de datos.
 	*
 	* @param conn Conexión a la base de datos.
 	* @throws SQLException Si ocurre un error en la consulta.
 	*/
	public void contarTorneos(Connection conn) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}
    	String query = "SELECT COUNT(*) AS total_torneos FROM torneo";
    	try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
        	if (rs.next()) {
            	int totalTorneos = rs.getInt("total_torneos");
            	JOptionPane.showMessageDialog(null, "Total de torneos registrados: " + totalTorneos, "Resultado",
                    	JOptionPane.INFORMATION_MESSAGE);
        	}
    	}
	}

	/**
 	* Muestra las rondas de un torneo específico junto con el número de partidos
 	* por ronda.
 	*
 	* @param conn 	Conexión a la base de datos.
 	* @param idTorneo ID del torneo a consultar.
 	* @throws SQLException Si ocurre un error en la consulta o el torneo no existe.
 	*/
	public void mostrarRondasPorTorneo(Connection conn, int idTorneo, JTextArea txtArea) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}
    	String query = "SELECT t.nombre AS torneo, r.nombre AS ronda, r.n_partidos " + "FROM torneo t "
            	+ "JOIN ronda r ON t.id_torneo = r.id_torneo " + "WHERE t.id_torneo = ?";
    	StringBuilder mensaje = new StringBuilder("Rondas del Torneo:\n\n");
    	try (PreparedStatement stmt = conn.prepareStatement(query)) {
        	stmt.setInt(1, idTorneo);
        	ResultSet rs = stmt.executeQuery();
        	boolean hayRondas = false;
        	String nombreTorneo = "";
        	if (rs.next()) {
            	nombreTorneo = rs.getString("torneo");
            	hayRondas = true;
            	mensaje.append("Torneo: ").append(nombreTorneo).append("\n");
            	mensaje.append("Ronda: ").append(rs.getString("ronda")).append("\nNúmero de partidos: ")
                    	.append(rs.getInt("n_partidos")).append("\n----------------------------------------\n");
        	}
        	while (rs.next()) {
            	mensaje.append("Ronda: ").append(rs.getString("ronda")).append("\nNúmero de partidos: ")
                    	.append(rs.getInt("n_partidos")).append("\n----------------------------------------\n");
        	}
        	if (!hayRondas) {
            	JOptionPane.showMessageDialog(null, "No se encontraron rondas para el torneo con ID " + idTorneo,
                    	"Sin Rondas", JOptionPane.WARNING_MESSAGE);
        	} else {
            	txtArea.setText(mensaje.toString());
        	}
    	}
	}

	/**
 	* Muestra la lista de torneos ordenados por número de rondas en orden
 	* descendente.
 	*
 	* @param conn Conexión a la base de datos.
 	* @throws SQLException Si ocurre un error en la consulta.
 	*/
	public void mostrarTorneosOrdenadosPorRondas(Connection conn, JTextArea txtArea) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}
    	String query = "SELECT id_torneo, nombre, lugar, es_Grand_Slam, n_rondas " + "FROM torneo "
            	+ "ORDER BY n_rondas DESC";
    	StringBuilder mensaje = new StringBuilder("Torneos Ordenados por Número de Rondas:\n\n");
    	try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
        	boolean hayTorneos = false;
        	while (rs.next()) {
            	hayTorneos = true;
            	mensaje.append("ID: ").append(rs.getInt("id_torneo")).append("\nNombre: ")
                    	.append(rs.getString("nombre")).append("\nLugar: ").append(rs.getString("lugar"))
                    	.append("\n¿Es Grand Slam?: ").append(rs.getBoolean("es_Grand_Slam") ? "Sí" : "No")
                    	.append("\nNúmero de rondas: ").append(rs.getInt("n_rondas"))
                    	.append("\n----------------------------------------\n");
        	}
        	if (!hayTorneos) {
            	JOptionPane.showMessageDialog(null, "No hay torneos registrados.", "Sin Torneos",
                    	JOptionPane.WARNING_MESSAGE);
        	} else {
            	txtArea.setText(mensaje.toString());
        	}
    	}
	}

	/**
 	* Obtiene el nombre completo del jugador que ha ha ganado un torneo específico.
 	* <p>
 	* Este método consulta la base de datos utilizando una función SQL llamada
 	* {@code ganador_torneo(id_torneo)}, que debe devolver el {@code id_jugador}
 	* ganador del torneo con el ID proporcionado. Luego, se recupera el nombre y
 	* apellidos del jugador correspondiente.
 	* </p>
 	*
 	* @param conn 	la conexión activa a la base de datos.
 	* @param idTorneo el ID del torneo del cual se desea obtener el ganador.
 	* @return una cadena con el nombre completo del jugador ganador, o un mensaje
 	*     	indicando que aún no se ha registrado un ganador para ese torneo.
 	* @throws SQLException si ocurre un error al comunicarse con la base de datos,
 	*                  	o si {@code conn} es {@code null}.
 	*/
	public void obtenerGanadorTorneo(Connection conn, int idTorneo, JTextArea txtArea) throws SQLException {
    	if (conn == null) {
        	JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                	JOptionPane.ERROR_MESSAGE);
        	throw new SQLException("No hay conexión con la base de datos.");
    	}

    	String query = "SELECT CONCAT(j.nombre, ' ', j.apellidos) AS GANADOR " + "FROM jugador j "
            	+ "JOIN jugador_torneo jt ON j.id_jugador = jt.id_jugador "
            	+ "JOIN torneo t ON jt.id_torneo = t.id_torneo " + "WHERE t.id_torneo = ? "
            	+ " AND j.id_jugador = ganador_torneo(?)";

    	try (PreparedStatement stmt = conn.prepareStatement(query)) {
        	stmt.setInt(1, idTorneo);
        	stmt.setInt(2, idTorneo);

        	try (ResultSet rs = stmt.executeQuery()) {
            	if (rs.next()) {
                	String ganador = rs.getString("GANADOR");

                	JOptionPane.showMessageDialog(null, "El ganador es " + rs.getString("GANADOR"));
            	} else {
                	JOptionPane.showMessageDialog(null, "No hay resultado registrados.", "Sin datos",
                        	JOptionPane.WARNING_MESSAGE);
            	}
        	}
    	}
	}
}


