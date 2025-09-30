package app.Interfaz;


import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import app.AudioManager.SoundPlayer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;


/**
 * Clase que representa la ventana principal de la aplicación TennisFantasy.
 * Configura y gestiona la interfaz gráfica con paneles para usuarios, equipos,
 * jugadores y torneos, así como una consola para mostrar consultas y banners
 * decorativos.
 */
public class Ventana extends JFrame {


    /**
     * Título de la aplicación.
     */
    final String APP_TITLE = "Super Tennis Fantasy";


    /**
     * Reproductor de sonido para la música de fondo.
     */
    private SoundPlayer player = new SoundPlayer();


    /**
     * Panel principal que contiene los demás paneles.
     */
    private JPanel jpMain;


    /**
     * Panel que contiene los botones de navegación.
     */
    private JPanel jpButtons;


    /**
     * Panel para opciones relacionadas con usuarios.
     */
    private JPanel jp_Users;


    /**
     * Panel para opciones relacionadas con equipos.
     */
    private JPanel jp_Teams;


    /**
     * Panel para opciones relacionadas con jugadores.
     */
    private JPanel jp_Players;


    /**
     * Panel para opciones relacionadas con torneos.
     */
    private JPanel jp_Tournament;


    /**
     * Área de texto para mostrar los resultados de las consultas.
     */
    private JTextArea jTxT_consultas = new JTextArea();


    /**
     * Constructor que inicializa y configura la ventana principal de la aplicación.
     */
    public Ventana() {
        super("Tennis Fantasy");
        setSize(1080, 920);
        setExtendedState(MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));
        jpMain = new JPanel();
        jpMain.setLayout(new BorderLayout());
        add(jpMain, BorderLayout.CENTER);


        // Sección de Título
        JPanel jpTitle = new JPanel();
        jpTitle.setBackground(Color.DARK_GRAY);
        jpTitle.setLayout(new FlowLayout());
        JLabel jlTitle = new JLabel(APP_TITLE);
        jlTitle.setAlignmentX(CENTER_ALIGNMENT);
        jlTitle.setForeground(Color.WHITE);
        add(jpTitle, BorderLayout.NORTH);
        jpTitle.add(jlTitle, BorderLayout.NORTH);


        // Panel de opciones
        jpButtons = new JPanel();
        jpButtons.setBackground(Color.gray);
        jpButtons.setLayout(new GridLayout(1, 4));
        jp_Users = new JPanel();
        jp_Teams = new JPanel();
        jp_Players = new JPanel();
        jp_Tournament = new JPanel();
        jpMain.add(jpButtons, BorderLayout.NORTH);


        // Botones de navegación
        JButton jb_Users = new JButton("Usuarios");
        jb_Users.setName("Users");
        JButton jb_Teams = new JButton("Equipos");
        jb_Teams.setName("Teams");
        JButton jb_Players = new JButton("Jugadores");
        jb_Players.setName("Players");
        JButton jb_Tournaments = new JButton("Torneos");
        jb_Tournaments.setName("Tournament");


        // Botones de retroceso
        JButton jb_Back = new JButton("Volver Atrás");
        jb_Back.setName("Back");
        JButton jb_Back2 = new JButton("Volver Atrás");
        jb_Back2.setName("Back2");
        JButton jb_Back3 = new JButton("Volver Atrás");
        jb_Back3.setName("Back3");
        JButton jb_Back4 = new JButton("Volver Atrás");
        jb_Back4.setName("Back4");


        // Botones de funcionalidades de usuarios
        JButton jb_Show_Users = new JButton("Mostrar usuarios");
        jb_Show_Users.setName("ShowUsers");
        JButton jb_Count_Users = new JButton("Contar número de usuarios totales");
        jb_Count_Users.setName("CountUsers");
        JButton jb_Average_Cost = new JButton("Media de coste de los equipos");
        jb_Average_Cost.setName("AverageCost");
        JButton jb_Show_Scores = new JButton("Mostrar Clasificación");
        jb_Show_Scores.setName("ShowScores");


        // Botones de jugadores
        JButton jb_Show_Player = new JButton("Mostrar Jugador");
        jb_Show_Player.setName("ShowPlayer");
        JButton jb_Show_Standings = new JButton("Mostrar Resultados");
        jb_Show_Standings.setName("ShowStandings");


        // Botones de equipos
        JButton jb_Add_Team = new JButton("Añadir equipo a un usuario");
        jb_Add_Team.setName("AddTeam");
        JButton jb_Show_Team = new JButton("Mostrar equipo de un usuario");
        jb_Show_Team.setName("ShowTeam");
        JButton jb_Delete_Team = new JButton("Borrar un equipo de un usuario.");
        jb_Delete_Team.setName("DeleteTeam");


        // Botones de torneos
        JButton jb_Show_Tournament_Info = new JButton("Mostrar Información de Torneos");
        jb_Show_Tournament_Info.setName("ShowTournamentInfo");
        JButton jb_Show_GrandSlam = new JButton("Mostrar Torneos GrandSlam");
        jb_Show_GrandSlam.setName("ShowGrandSlam");
        JButton jb_Order_By_Rounds = new JButton("Ordenar torneos por rondas");
        jb_Order_By_Rounds.setName("OrderByRounds");
        JButton jb_Show_Rounds = new JButton("Mostrar rondas de torneos");
        jb_Show_Rounds.setName("ShowRounds");
        JButton jb_Show_Winner = new JButton("Mostrar ganador del torneo");
        jb_Show_Winner.setName("ShowWinnerPlayer");


        // Listeners para cambio de paneles
        jb_Users.addActionListener(new Listener_Menus(this));
        jb_Teams.addActionListener(new Listener_Menus(this));
        jb_Players.addActionListener(new Listener_Menus(this));
        jb_Tournaments.addActionListener(new Listener_Menus(this));


        // Listeners para botones de retroceso
        jb_Back.addActionListener(new Listener_Menus(this));
        jb_Back2.addActionListener(new Listener_Menus(this));
        jb_Back3.addActionListener(new Listener_Menus(this));
        jb_Back4.addActionListener(new Listener_Menus(this));


        // Listeners para botones de funcionalidades
        jb_Show_Users.addActionListener(new Listener(this));
        jb_Count_Users.addActionListener(new Listener(this));
        jb_Average_Cost.addActionListener(new Listener(this));
        jb_Show_Scores.addActionListener(new Listener(this));
        jb_Show_Player.addActionListener(new Listener(this));
        jb_Show_Standings.addActionListener(new Listener(this));
        jb_Add_Team.addActionListener(new Listener(this));
        jb_Show_Team.addActionListener(new Listener(this));
        jb_Show_Tournament_Info.addActionListener(new Listener(this));
        jb_Show_GrandSlam.addActionListener(new Listener(this));
        jb_Order_By_Rounds.addActionListener(new Listener(this));
        jb_Show_Rounds.addActionListener(new Listener(this));
        jb_Show_Winner.addActionListener(new Listener(this));
        jb_Delete_Team.addActionListener(new Listener(this));


        // Configuración de paneles
        jpButtons.add(jb_Users);
        jpButtons.add(jb_Teams);
        jpButtons.add(jb_Players);
        jpButtons.add(jb_Tournaments);


        jp_Users.add(jb_Show_Users);
        jp_Users.add(jb_Count_Users);
        jp_Users.add(jb_Back);


        jp_Teams.add(jb_Add_Team);
        jp_Teams.add(jb_Show_Team);
        jp_Teams.add(jb_Average_Cost);
        jp_Teams.add(jb_Show_Scores);
        jp_Teams.add(jb_Delete_Team);
        jp_Teams.add(jb_Back2);


        jp_Players.add(jb_Show_Player);
        jp_Players.add(jb_Show_Standings);
        jp_Players.add(jb_Back3);


        jp_Tournament.add(jb_Show_Tournament_Info);
        jp_Tournament.add(jb_Show_GrandSlam);
        jp_Tournament.add(jb_Order_By_Rounds);
        jp_Tournament.add(jb_Show_Rounds);
        jp_Tournament.add(jb_Show_Winner);
        jp_Tournament.add(jb_Back4);


        // Sección de Consultas
        JPanel jpConsultas = new JPanel();
        jpConsultas.setLayout(new BorderLayout());


        JPanel consolaTitle = new JPanel();
        consolaTitle.setLayout(new BorderLayout());
        JLabel labelTop = new JLabel("CONSOLA");
        consolaTitle.add(labelTop, BorderLayout.CENTER);


        jpConsultas.add(consolaTitle, BorderLayout.NORTH);


        jTxT_consultas.setEditable(false);
        JScrollPane scrollPaneConsultas = new JScrollPane(jTxT_consultas);
        scrollPaneConsultas.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPaneConsultas.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        jpConsultas.add(scrollPaneConsultas, BorderLayout.CENTER);


        jpMain.add(jpConsultas, BorderLayout.CENTER);


        // Banners
        String leftBanner = "/img/leftBanner.jpg";
        String rightBanner = "/img/rightBanner.jpg";
        ImageIcon bannerL = createScaledIcon(leftBanner, 300, 1080);
        ImageIcon bannerR = createScaledIcon(rightBanner, 300, 1080);


        JLabel labelRight = new JLabel();
        JLabel labelLeft = new JLabel();
        labelRight.setIcon(bannerR);
        labelLeft.setIcon(bannerL);
        jpMain.add(labelRight, BorderLayout.EAST);
        jpMain.add(labelLeft, BorderLayout.WEST);


        // Botón para limpiar consola
        JButton jb_Limpiar = new JButton("Limpiar Consola");
        jb_Limpiar.setName("Limpiar");
        jb_Limpiar.addActionListener(new Listener(this));
        jpConsultas.add(jb_Limpiar, BorderLayout.SOUTH);


        // Configuración de audio
        player.loadSound("src/audio/MainMenu.wav");
        player.setVolume(-20.0f);
        player.play(true);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    /**
     * Obtiene el panel principal de la ventana.
     *
     * @return el panel principal
     */
    public JPanel getJpMain() {
        return jpMain;
    }


    /**
     * Establece el panel principal de la ventana.
     *
     * @param jpMain el nuevo panel principal
     */
    public void setJpMain(JPanel jpMain) {
        this.jpMain = jpMain;
    }


    /**
     * Obtiene el panel de botones de navegación.
     *
     * @return el panel de botones
     */
    public JPanel getJpButtons() {
        return jpButtons;
    }


    /**
     * Establece el panel de botones de navegación.
     *
     * @param jpButtons el nuevo panel de botones
     */
    public void setJpButtons(JPanel jpButtons) {
        this.jpButtons = jpButtons;
    }


    /**
     * Obtiene el panel de opciones de usuarios.
     *
     * @return el panel de usuarios
     */
    public JPanel getJp_Users() {
        return jp_Users;
    }


    /**
     * Establece el panel de opciones de usuarios.
     *
     * @param jp_Users el nuevo panel de usuarios
     */
    public void setJp_Users(JPanel jp_Users) {
        this.jp_Users = jp_Users;
    }


    /**
     * Obtiene el panel de opciones de equipos.
     *
     * @return el panel de equipos
     */
    public JPanel getJp_Teams() {
        return jp_Teams;
    }


    /**
     * Establece el panel de opciones de equipos.
     *
     * @param jp_Teams el nuevo panel de equipos
     */
    public void setJp_Teams(JPanel jp_Teams) {
        this.jp_Teams = jp_Teams;
    }


    /**
     * Obtiene el panel de opciones de jugadores.
     *
     * @return el panel de jugadores
     */
    public JPanel getJp_Players() {
        return jp_Players;
    }


    /**
     * Establece el panel de opciones de jugadores.
     *
     * @param jp_Players el nuevo panel de jugadores
     */
    public void setJp_Players(JPanel jp_Players) {
        this.jp_Players = jp_Players;
    }


    /**
     * Obtiene el panel de opciones de torneos.
     *
     * @return el panel de torneos
     */
    public JPanel getJp_Tournament() {
        return jp_Tournament;
    }


    /**
     * Establece el panel de opciones de torneos.
     *
     * @param jp_Tournament el nuevo panel de torneos
     */
    public void setJp_Tournament(JPanel jp_Tournament) {
        this.jp_Tournament = jp_Tournament;
    }


    /**
     * Obtiene el área de texto para mostrar consultas.
     *
     * @return el área de texto de consultas
     */
    public JTextArea getjTxT_consultas() {
        return jTxT_consultas;
    }


    /**
     * Establece el área de texto para mostrar consultas.
     *
     * @param jTxT_consultas el nuevo área de texto de consultas
     */
    public void setjTxT_consultas(JTextArea jTxT_consultas) {
        this.jTxT_consultas = jTxT_consultas;
    }


    /**
     * Obtiene el reproductor de sonido.
     *
     * @return el reproductor de sonido
     */
    public SoundPlayer getPlayer() {
        return player;
    }


    /**
     * Establece el reproductor de sonido.
     *
     * @param player el nuevo reproductor de sonido
     */
    public void setPlayer(SoundPlayer player) {
        this.player = player;
    }


    /**
     * Obtiene el título de la aplicación.
     *
     * @return el título de la aplicación
     */
    public String getAPP_TITLE() {
        return APP_TITLE;
    }


    /**
     * Crea un ícono escalado a partir de una ruta de imagen.
     *
     * @param path   la ruta del recurso de la imagen
     * @param width  el ancho deseado
     * @param height el alto deseado
     * @return un {@code ImageIcon} escalado
     */
    private ImageIcon createScaledIcon(String path, int width, int height) {
        java.net.URL imgURL = getClass().getResource(path);
        if (imgURL == null) {
            System.err.println("Image not found: " + path);
            imgURL = getClass().getResource("/img/jugadores/default_player.jpg");
            if (imgURL == null) {
                return new ImageIcon();
            }
        }
        ImageIcon icon = new ImageIcon(imgURL);
        Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
}

