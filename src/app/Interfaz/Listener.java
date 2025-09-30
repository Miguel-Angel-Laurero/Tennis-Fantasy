package app.Interfaz;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;


import javax.swing.JButton;
import javax.swing.JOptionPane;
import app.Clases.UsuarioService;
import app.Clases.UsuarioService.PresupuestoExcedidoException;
import app.AudioManager.SoundPlayer;
import app.Clases.EquipoService;
import app.Clases.JugadorService;
import app.Clases.TorneoService;


/**
 * Clase que implementa {@code ActionListener} para gestionar los eventos de los
 * botones en la interfaz gráfica de la aplicación TennisFantasy. Ejecuta
 * acciones específicas según el botón presionado, interactuando con los
 * servicios de usuarios, torneos, equipos y jugadores.
 */
public class Listener implements ActionListener {


    /**
     * Servicio para operaciones relacionadas con usuarios en la base de datos.
     */
    private final UsuarioService usuarioService;


    /**
     * Servicio para operaciones relacionadas con torneos en la base de datos.
     */
    private final TorneoService torneoService;


    /**
     * Servicio para operaciones relacionadas con jugadores en la base de datos.
     */
    private final JugadorService jugadorService;


    /**
     * Componente de reproducción de sonido (no utilizado actualmente).
     */
    SoundPlayer player;


    /**
     * Referencia a la ventana principal de la aplicación.
     */
    private Ventana v;


    /**
     * Referencia a la ventana de login.
     */
    private VentanaLogin vLogin;


    /**
     * Constructor que inicializa el listener con la ventana principal.
     *
     * @param v la ventana principal de la aplicación
     */
    public Listener(Ventana v) {
        this.usuarioService = new UsuarioService();
        this.torneoService = new TorneoService();
        this.jugadorService = new JugadorService();
        this.v = v;
    }


    /**
     * Constructor que inicializa el listener con la ventana de login.
     *
     * @param vLogin la ventana de inicio de sesión
     */
    public Listener(VentanaLogin vLogin) {
        this.usuarioService = new UsuarioService();
        this.torneoService = new TorneoService();
        this.jugadorService = new JugadorService();
        this.vLogin = vLogin;
    }


    /**
     * Constructor por defecto que inicializa los servicios de usuarios, torneos y
     * jugadores.
     */
    public Listener() {
        this.usuarioService = new UsuarioService();
        this.torneoService = new TorneoService();
        this.jugadorService = new JugadorService();
    }


    /**
     * Maneja los eventos de acción generados por los botones, ejecutando la lógica
     * correspondiente según el nombre del botón presionado.
     *
     * @param e el evento de acción generado
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton boton = (JButton) e.getSource();
        String opcion = boton.getName();
        String idStr;


        switch (opcion) {
        case "Login":
            String user = vLogin.getjTxT_User().getText();
            String pass = new String(vLogin.getj_Pass().getPassword());
            usuarioService.LoginUsuario(usuarioService.conexion, user, pass, vLogin);
            vLogin.getjTxT_User().setText("");
            vLogin.getj_Pass().setText("");
            break;


        case "CreateUser":
            user = vLogin.getjTxT_User().getText();
            pass = new String(vLogin.getj_Pass().getPassword());
            try {
                usuarioService.registrarUsuario(usuarioService.conexion, user, pass, vLogin);
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(null, "Error al registrar usuario: " + e1.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            vLogin.getjTxT_User().setText("");
            vLogin.getj_Pass().setText("");
            break;


        case "ShowUsers":
            usuarioService.mostrarUsuarios(usuarioService.conexion, v.getjTxT_consultas());
            break;


        case "AddUser":
            // Funcionalidad pendiente o sin uso
            break;


        case "CountUsers":
            try {
                int totalUsuarios = usuarioService.contarUsuarios(usuarioService.conexion);
                JOptionPane.showMessageDialog(null, "Total de usuarios registrados: " + totalUsuarios, "Resultado",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al contar usuarios: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "AverageCost":
            try {
                usuarioService.mostrarCostoPromedioEquipos(usuarioService.conexion);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al calcular costo promedio: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "AddTeam":
            idStr = JOptionPane.showInputDialog("Ingrese el ID del usuario:");
            SeleccionEquipo dialog = new SeleccionEquipo(this.v);
            dialog.setVisible(true);
            int idPlayer = SeleccionEquipo.devolverDatos();
            int idTrainer = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del entrenador:"));
            int idTournament = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del torneo:"));
            try {
                int idUsuario = Integer.parseInt(idStr);
                usuarioService.agregarEquipoUsuario(UsuarioService.conexion, idUsuario, idPlayer, idTrainer,
                        idTournament);
                JOptionPane.showMessageDialog(null, "Equipo añadido exitosamente.");
            } catch (PresupuestoExcedidoException ex) {
                JOptionPane.showMessageDialog(null, "Error al añadir equipo: " + ex.getMessage(), "ERROR",
                        JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error de base de datos: " + ex.getMessage(), "ERROR",
                        JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowTeam":
            idStr = JOptionPane.showInputDialog("Ingrese el ID del usuario:");
            try {
                int idUsuario = Integer.parseInt(idStr);
                usuarioService.mostrarEquipoUsuario(usuarioService.conexion, idUsuario);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al mostrar el equipo: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowScores":
            EquipoService.clasificacionUsuarios(UsuarioService.conexion, v.getjTxT_consultas());
            break;


        case "ShowPlayer":
            jugadorService.mostrarJugadores(UsuarioService.conexion, v.getjTxT_consultas());
            break;


        case "ShowStandings":
            try {
                idStr = JOptionPane.showInputDialog("Ingrese el id de torneo: ");
                int idTorneo = Integer.parseInt(idStr);
                jugadorService.mostrarResultados(UsuarioService.conexion, idTorneo, v.getjTxT_consultas());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowTournamentInfo":
            try {
                torneoService.mostrarTorneos(UsuarioService.conexion, v.getjTxT_consultas());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al mostrar información de torneos: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowGrandSlam":
            try {
                torneoService.mostrarTorneosGrandSlam(UsuarioService.conexion, v.getjTxT_consultas());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al mostrar información de torneos: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "OrderByRounds":
            try {
                torneoService.mostrarTorneosOrdenadosPorRondas(UsuarioService.conexion, v.getjTxT_consultas());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al mostrar información de torneos: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowRounds":
            idStr = JOptionPane.showInputDialog("Ingrese el ID del torneo:");
            try {
                int idTorneo = Integer.parseInt(idStr);
                torneoService.mostrarRondasPorTorneo(UsuarioService.conexion, idTorneo, v.getjTxT_consultas());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "ShowWinnerPlayer":
            idStr = JOptionPane.showInputDialog("Ingrese el ID del torneo:");
            try {
                int idTorneo = Integer.parseInt(idStr);
                torneoService.obtenerGanadorTorneo(UsuarioService.conexion, idTorneo, v.getjTxT_consultas());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            break;


        case "Limpiar":
            usuarioService.LimpiarConsola(v.getjTxT_consultas());
            break;


        case "DeleteTeam":
            idStr = JOptionPane.showInputDialog("Ingrese el id del usuario");
            try {
                int idUsuario = Integer.parseInt(idStr);
                EquipoService.borrarEquipoUsuario(UsuarioService.conexion, idUsuario);
            } catch (SQLException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            break;


        default:
            JOptionPane.showMessageDialog(null, "La opción elegida no es correcta.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            break;
        }
    }
}

