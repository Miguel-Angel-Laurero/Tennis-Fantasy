package app.Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import app.MySQLConnection;
import app.Interfaz.Ventana;
import app.Interfaz.VentanaLogin;

/**
 * Clase de servicio para gestionar operaciones relacionadas con los usuarios en
 * la aplicación TennisFantasy. Proporciona métodos para interactuar con la base
 * de datos MySQL, como autenticación de usuarios, registro, gestión de equipos,
 * consulta de información y cálculo de costos.
 */
public class UsuarioService {

    /**
     * Conexión a la base de datos MySQL utilizada por los métodos de esta clase.
     */
    public static Connection conexion;

    /**
     * Constructor que establece la conexión con la base de datos al instanciar la
     * clase.
     */
    public UsuarioService() {
        EstablecerConexion();
    }

    /**
     * Realiza la autenticación de un usuario verificando su nombre de usuario y
     * contraseña. Si la autenticación es exitosa, abre la ventana principal y
     * cierra la ventana de login.
     *
     * @param conn   la conexión a la base de datos utilizada para ejecutar la
     *               consulta
     * @param user   el nombre de usuario proporcionado
     * @param pass   la contraseña proporcionada
     * @param vlogin la ventana de login que invoca este método
     */
    public void LoginUsuario(Connection conn, String user, String pass, VentanaLogin vlogin) {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        String query = "SELECT * FROM usuario";
        try (Statement comando = conn.createStatement()) {
            ResultSet resultado = comando.executeQuery(query);
            boolean hayUsuarios = false;
            boolean encontrado = false;
            while (resultado.next()) {
                hayUsuarios = true;
                if (resultado.getString(2).equalsIgnoreCase(user) && resultado.getString(4).equalsIgnoreCase(pass)) {
                    encontrado = true;
                    JOptionPane.showMessageDialog(null, "Conexión exitosa");
                    vlogin.getPlayer().stop();
                    new Ventana();
                    vlogin.setVisible(false);
                }
            }
            if (!encontrado) {
                JOptionPane.showMessageDialog(null, "No hay usuarios registrados con ese nombre.", "Sin Usuario",
                        JOptionPane.WARNING_MESSAGE);
            }
            if (!hayUsuarios) {
                JOptionPane.showMessageDialog(null, "No hay usuarios registrados con ese nombre.", "Sin Usuario",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar usuarios: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Establece la conexión con la base de datos utilizando la clase
     * MySQLConnection. Inicializa el campo {@code conexion} con una conexión
     * activa.
     */
    public static void EstablecerConexion() {
        MySQLConnection db = new MySQLConnection();
        conexion = db.mySQLConnect();
    }

    /**
     * Limpia el contenido mostrado en un JTextArea.
     *
     * @param txtArea el JTextArea que se desea limpiar
     */
    public static void LimpiarConsola(JTextArea txtArea) {
        txtArea.setText("");
    }

    /**
     * Excepción personalizada para manejar casos en los que el costo de un equipo
     * excede el presupuesto del usuario.
     */
    public static class PresupuestoExcedidoException extends Exception {
        /**
         * Constructor de la excepción con un mensaje descriptivo.
         *
         * @param message el mensaje que describe el motivo del error
         */
        public PresupuestoExcedidoException(String message) {
            super(message);
        }
    }

    /**
     * Registra un nuevo usuario en la base de datos con el nombre de usuario y
     * contraseña proporcionados. Verifica que el nombre de usuario no esté en uso
     * antes de realizar el registro.
     *
     * @param conn   la conexión a la base de datos utilizada para ejecutar la
     *               consulta
     * @param user   el nombre de usuario para el nuevo usuario
     * @param pass   la contraseña para el nuevo usuario
     * @param vlogin la ventana de login que invoca este método
     * @throws SQLException si el nombre de usuario ya está en uso o si ocurre un
     *                      error al ejecutar la consulta
     */
    public void registrarUsuario(Connection conn, String user, String pass, VentanaLogin vlogin) throws SQLException {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        String checkSql = "SELECT COUNT(*) FROM usuario WHERE nombre_usuario = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, user);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                throw new SQLException("El nombre de usuario ya está en uso");
            }
        }
        String sql = "INSERT INTO usuario (nombre_usuario, fecha_registro, contraseña) VALUES (?, CURRENT_DATE, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user);
            pstmt.setString(2, pass);
            pstmt.executeUpdate();
            vlogin.getPlayer().stop();
            new Ventana();
        }
    }

    /**
     * Muestra la lista de usuarios registrados en la base de datos en un JTextArea.
     * Incluye información como ID, nombre, fecha de registro y contraseña de cada
     * usuario.
     *
     * @param conn    la conexión a la base de datos utilizada para ejecutar la
     *                consulta
     * @param txtArea el JTextArea donde se mostrará la lista de usuarios
     */
    public static void mostrarUsuarios(Connection conn, JTextArea txtArea) {
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Error: No hay conexión con la base de datos.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        String query = "SELECT * FROM usuario";
        StringBuilder mensaje = new StringBuilder("Lista de Usuarios:\n\n");
        try (Statement comando = conn.createStatement()) {
            ResultSet resultado = comando.executeQuery(query);
            boolean hayUsuarios = false;
            while (resultado.next()) {
                hayUsuarios = true;
                mensaje.append("ID: ").append(resultado.getInt(1)).append("\nNombre: ").append(resultado.getString(2))
                        .append("\nFecha Registro: ").append(resultado.getString(3)).append("\nContraseña: ")
                        .append(resultado.getString(4)).append("\n------------------------------------------\n");
            }
            if (!hayUsuarios) {
                JOptionPane.showMessageDialog(null, "No hay usuarios registrados.", "Sin Usuarios",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                txtArea.setText(mensaje.toString());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar usuarios: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Agrega un nuevo registro a la tabla equipo_usuario, validando que el costo
     * total del equipo no exceda el presupuesto del usuario.
     *
     * @param conn           la conexión a la base de datos utilizada para ejecutar
     *                       la consulta
     * @param idUsuario      el ID del usuario que agrega el equipo
     * @param idJugador      el ID del jugador a incluir en el equipo
     * @param idEntrenador   el ID del entrenador a incluir en el equipo
     * @param idPatrocinador el ID del patrocinador a incluir en el equipo
     * @throws PresupuestoExcedidoException si el costo total excede el presupuesto
     *                                      del usuario
     * @throws SQLException                 si ocurre un error al consultar o
     *                                      insertar en la base de datos
     */
    public void agregarEquipoUsuario(Connection conn, int idUsuario, int idJugador, int idEntrenador,
            int idPatrocinador) throws PresupuestoExcedidoException, SQLException {
        int presupuestoUsuario = getPresupuestoUsuario(conn, idUsuario);
        int costoTotal = calcularCostoEquipoActual(conn, idUsuario);
        costoTotal += getPrecioJugador(conn, idJugador) + getPrecioEntrenador(conn, idEntrenador)
                + getPrecioPatrocinador(conn, idPatrocinador);
        if (costoTotal > presupuestoUsuario) {
            throw new PresupuestoExcedidoException("Error: El costo total del equipo (" + costoTotal
                    + ") excede el presupuesto del usuario (" + presupuestoUsuario + ").");
        }
        insertarEquipoUsuario(conn, idUsuario, idJugador, idEntrenador, idPatrocinador);
    }

    /**
     * Obtiene el presupuesto de un usuario específico desde la base de datos.
     *
     * @param conn      la conexión a la base de datos utilizada para ejecutar la
     *                  consulta
     * @param idUsuario el ID del usuario cuyo presupuesto se consulta
     * @return el presupuesto del usuario
     * @throws SQLException si el usuario no se encuentra o si ocurre un error al
     *                      ejecutar la consulta
     */
    private int getPresupuestoUsuario(Connection conn, int idUsuario) throws SQLException {
        String sql = "SELECT presupuesto FROM usuario WHERE id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("presupuesto");
            } else {
                throw new SQLException("Usuario no encontrado: " + idUsuario);
            }
        }
    }

    /**
     * Calcula el costo total del equipo actual de un usuario, sumando los precios
     * de jugadores, entrenadores y patrocinadores asociados.
     *
     * @param conn      la conexión a la base de datos utilizada para ejecutar la
     *                  consulta
     * @param idUsuario el ID del usuario cuyo equipo se evalúa
     * @return el costo total del equipo, o 0 si no hay equipo
     * @throws SQLException si ocurre un error al ejecutar la consulta
     */
    private int calcularCostoEquipoActual(Connection conn, int idUsuario) throws SQLException {
        String sql = "SELECT SUM(j.precio) + SUM(e.precio) + SUM(p.precio) AS total_cost " + "FROM equipo_usuario eu "
                + "LEFT JOIN jugador j ON eu.id_jugador = j.id_jugador "
                + "LEFT JOIN entrenador e ON eu.id_entrenador = e.id_entrenador "
                + "LEFT JOIN patrocinador p ON eu.id_patrocinador = p.id_patrocinador " + "WHERE eu.id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total_cost");
            }
            return 0;
        }
    }

    /**
     * Obtiene el precio de un jugador específico desde la base de datos.
     *
     * @param conn      la conexión a la base de datos utilizada para ejecutar la
     *                  consulta
     * @param idJugador el ID del jugador cuyo precio se consulta
     * @return el precio del jugador
     * @throws SQLException si el jugador no se encuentra o si ocurre un error al
     *                      ejecutar la consulta
     */
    private int getPrecioJugador(Connection conn, int idJugador) throws SQLException {
        String sql = "SELECT precio FROM jugador WHERE id_jugador = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idJugador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("precio");
            } else {
                throw new SQLException("Jugador no encontrado: " + idJugador);
            }
        }
    }

    /**
     * Obtiene el precio de un entrenador específico desde la base de datos.
     *
     * @param conn         la conexión a la base de datos utilizada para ejecutar la
     *                     consulta
     * @param idEntrenador el ID del entrenador cuyo precio se consulta
     * @return el precio del entrenador
     * @throws SQLException si el entrenador no se encuentra o si ocurre un error al
     *                      ejecutar la consulta
     */
    private int getPrecioEntrenador(Connection conn, int idEntrenador) throws SQLException {
        String sql = "SELECT precio FROM entrenador WHERE id_entrenador = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEntrenador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("precio");
            } else {
                throw new SQLException("Entrenador no encontrado: " + idEntrenador);
            }
        }
    }

    /**
     * Obtiene el precio de un patrocinador específico desde la base de datos.
     *
     * @param conn           la conexión a la base de datos utilizada para ejecutar
     *                       la consulta
     * @param idPatrocinador el ID del patrocinador cuyo precio se consulta
     * @return el precio del patrocinador
     * @throws SQLException si el patrocinador no se encuentra o si ocurre un error
     *                      al ejecutar la consulta
     */
    private int getPrecioPatrocinador(Connection conn, int idPatrocinador) throws SQLException {
        String sql = "SELECT precio FROM patrocinador WHERE id_patrocinador = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPatrocinador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("precio");
            } else {
                throw new SQLException("Patrocinador no encontrado: " + idPatrocinador);
            }
        }
    }

    /**
     * Inserta un nuevo registro en la tabla equipo_usuario con los IDs
     * proporcionados.
     *
     * @param conn           la conexión a la base de datos utilizada para ejecutar
     *                       la consulta
     * @param idUsuario      el ID del usuario
     * @param idJugador      el ID del jugador
     * @param idEntrenador   el ID del entrenador
     * @param idPatrocinador el ID del patrocinador
     * @throws SQLException si ocurre un error al insertar el registro
     */
    private void insertarEquipoUsuario(Connection conn, int idUsuario, int idJugador, int idEntrenador,
            int idPatrocinador) throws SQLException {
        String sql = "INSERT INTO equipo_usuario (id_usuario, id_jugador, id_entrenador, id_patrocinador) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idJugador);
            stmt.setInt(3, idEntrenador);
            stmt.setInt(4, idPatrocinador);
            stmt.executeUpdate();
        }
    }

    /**
     * Cuenta el número total de usuarios registrados en la base de datos.
     *
     * @param conn la conexión a la base de datos utilizada para ejecutar la
     *             consulta
     * @return el número total de usuarios, o 0 si no hay resultados
     * @throws SQLException si ocurre un error al ejecutar la consulta
     */
    public static int contarUsuarios(Connection conn) throws SQLException {
        String query = "SELECT COUNT(*) AS total_usuarios FROM usuario";
        try (Statement comando = conn.createStatement()) {
            ResultSet resultado = comando.executeQuery(query);
            if (resultado.next()) {
                return resultado.getInt("total_usuarios");
            }
            return 0;
        }
    }

    /**
     * Muestra la información del equipo de un usuario específico en un cuadro de
     * diálogo. Incluye el nombre del usuario, jugador, entrenador y patrocinador.
     *
     * @param conn      la conexión a la base de datos utilizada para ejecutar la
     *                  consulta
     * @param idUsuario el ID del usuario cuyo equipo se desea consultar
     * @throws SQLException si ocurre un error al ejecutar la consulta
     */
    public static void mostrarEquipoUsuario(Connection conn, int idUsuario) throws SQLException {
        String query = "SELECT u.nombre_usuario, j.nombre AS jugador, e.nombre AS entrenador, p.nombre AS patrocinador "
                + "FROM equipo_usuario eu " + "JOIN usuario u ON eu.id_usuario = u.id_usuario "
                + "JOIN jugador j ON eu.id_jugador = j.id_jugador "
                + "JOIN entrenador e ON eu.id_entrenador = e.id_entrenador "
                + "JOIN patrocinador p ON eu.id_patrocinador = p.id_patrocinador " + "WHERE u.id_usuario = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idUsuario);
            ResultSet resultado = stmt.executeQuery();
            if (resultado.next()) {
                String mensaje = "Usuario: " + resultado.getString("nombre_usuario") + "\n" + "Jugador: "
                        + resultado.getString("jugador") + "\n" + "Entrenador: " + resultado.getString("entrenador")
                        + "\n" + "Patrocinador: " + resultado.getString("patrocinador");
                JOptionPane.showMessageDialog(null, mensaje, "Equipo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró equipo para el usuario " + idUsuario, "Sin Equipo",
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /**
     * Calcula el costo promedio de los equipos de todos los usuarios y lo muestra
     * en un cuadro de diálogo. El costo incluye los precios de jugadores,
     * entrenadores y patrocinadores.
     *
     * @param conn la conexión a la base de datos utilizada para ejecutar la
     *             consulta
     * @throws SQLException si ocurre un error al ejecutar la consulta
     */
    public static void mostrarCostoPromedioEquipos(Connection conn) throws SQLException {
        String query = "SELECT AVG(total_cost) AS costo_promedio \r\n" + "FROM (\r\n"
                + "            SELECT SUM(j.precio+e.precio+p.precio) AS total_cost     \r\n"
                + "                FROM equipo_usuario eu\r\n"
                + "                LEFT JOIN jugador j ON eu.id_jugador = j.id_jugador\r\n"
                + "                LEFT JOIN entrenador e ON eu.id_entrenador = e.id_entrenador\r\n"
                + "                LEFT JOIN patrocinador p ON eu.id_patrocinador = p.id_patrocinador\r\n"
                + "                GROUP BY eu.id_usuario ) AS costos";
        try (Statement comando = conn.createStatement()) {
            ResultSet resultado = comando.executeQuery(query);
            if (resultado.next()) {
                double costoPromedio = resultado.getDouble(1);
                String mensaje = String.format("Costo promedio de los equipos: €%.2f", costoPromedio);
                JOptionPane.showMessageDialog(null, mensaje, "Costo Promedio", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "No hay equipos registrados.", "Sin Datos",
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}

