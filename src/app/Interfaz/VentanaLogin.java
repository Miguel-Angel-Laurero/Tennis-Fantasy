package app.Interfaz;


import app.AudioManager.SoundPlayer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


/**
 * Clase que representa la ventana de inicio de sesión de la aplicación
 * TennisFantasy. Permite a los usuarios ingresar su nombre de usuario y
 * contraseña para autenticarse o crear una nueva cuenta.
 */
public class VentanaLogin extends JFrame {


    /**
     * Título de la aplicación.
     */
    final String APP_TITLE = "Super Tennis Fantasy";


    /**
     * Reproductor de sonido para la música de fondo.
     */
    private SoundPlayer player = new SoundPlayer();


    /**
     * Panel principal con fondo personalizado.
     */
    private BackgroundPanel jpLogin;


    /**
     * Panel para el título de la ventana.
     */
    private JPanel jpTitle;


    /**
     * Panel para el botón de login.
     */
    private JPanel jpLoginButton;


    /**
     * Panel para el botón de crear usuario.
     */
    private JPanel jpCreateButton;


    /**
     * Panel para el campo de usuario.
     */
    private JPanel jpUser;


    /**
     * Panel para el campo de contraseña.
     */
    private JPanel jpPass;


    /**
     * Panel vacío para espaciado.
     */
    private JPanel jpEmpty;


    /**
     * Etiqueta del título de la aplicación.
     */
    private JLabel jl_Title = new JLabel("Super Tennis Fantasy");


    /**
     * Etiqueta para el campo de usuario.
     */
    private JLabel jl_User = new BorderedLabel("Usuario: ");


    /**
     * Etiqueta para el campo de contraseña.
     */
    private JLabel jl_Pass = new BorderedLabel("Contraseña: ");


    /**
     * Campo de texto para el nombre de usuario.
     */
    private JTextField jTxT_User = new JTextField();


    /**
     * Campo de contraseña.
     */
    private JPasswordField j_Pass = new JPasswordField();


    /**
     * Botón para iniciar sesión.
     */
    private JButton jb_Login = new JButton("Login");


    /**
     * Botón para crear un nuevo usuario.
     */
    private JButton jb_Create_User = new JButton("Crear usuario");


    /**
     * Constructor que inicializa y configura la ventana de login.
     */
    public VentanaLogin() {
        super("Super Tennis Fantasy");
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        jpLogin = new BackgroundPanel();
        jpLogin.setLayout(new GridLayout(7, 1));
        setSize(650, 400);


        jpEmpty = new JPanel();
        jpLoginButton = new JPanel();
        jpLoginButton.setLayout(new FlowLayout());
        jpCreateButton = new JPanel();
        jpCreateButton.setLayout(new FlowLayout());
        jpUser = new JPanel();
        jpUser.setLayout(new FlowLayout());
        jpPass = new JPanel();
        jpPass.setLayout(new FlowLayout());


        jpLoginButton.add(jb_Login);
        jpCreateButton.add(jb_Create_User);
        jpUser.add(jl_User);
        jpUser.add(jTxT_User);
        jpPass.add(jl_Pass);
        jpPass.add(j_Pass);


        add(jpLogin, BorderLayout.CENTER);
        jpTitle = new JPanel();
        add(jpTitle, BorderLayout.NORTH);


        jpLoginButton.setPreferredSize(new Dimension(400, 200));
        jpCreateButton.setPreferredSize(new Dimension(400, 200));
        jTxT_User.setPreferredSize(new Dimension(200, 50));
        j_Pass.setPreferredSize(new Dimension(200, 50));
        jl_User.setPreferredSize(new Dimension(200, 50));
        jl_Pass.setPreferredSize(new Dimension(200, 50));


        jpLoginButton.setOpaque(false);
        jpCreateButton.setOpaque(false);
        jpEmpty.setOpaque(false);
        jpUser.setOpaque(false);
        jpPass.setOpaque(false);


        jTxT_User.setBackground(Color.WHITE);
        j_Pass.setBackground(Color.WHITE);
        jl_User.setBackground(Color.WHITE);
        jl_User.setFont(new Font("Arial", Font.BOLD, 24));
        j_Pass.setBackground(Color.WHITE);
        jl_Pass.setFont(new Font("Arial", Font.BOLD, 24));
        jl_User.setForeground(Color.WHITE);
        jl_Pass.setForeground(Color.WHITE);


        jb_Login.setName("Login");
        jb_Create_User.setName("CreateUser");
        jpTitle.add(jl_Title, BorderLayout.NORTH);
        jpLogin.add(jpEmpty);
        jpLogin.add(jpUser);
        jpLogin.add(jpPass);
        jpLogin.add(jpLoginButton);
        jpLogin.add(jpCreateButton);


        jb_Login.addActionListener(new Listener(this));
        jb_Create_User.addActionListener(new Listener(this));


        jTxT_User.addKeyListener(new KeyPressed(this));
        j_Pass.addKeyListener(new KeyPressed(this));
        setFocusable(true);
        requestFocusInWindow();


        player.loadSound("src/audio/Title.wav");
        player.setVolume(-20.0f);
        player.play(true);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    /**
     * Obtiene el panel principal de login.
     *
     * @return el panel de login
     */
    public JPanel getJpLogin() {
        return jpLogin;
    }


    /**
     * Establece el panel principal de login.
     *
     * @param jpLogin el nuevo panel de login
     */
    public void setJpLogin(BackgroundPanel jpLogin) {
        this.jpLogin = jpLogin;
    }


    /**
     * Obtiene el panel del título.
     *
     * @return el panel del título
     */
    public JPanel getJpTitle() {
        return jpTitle;
    }


    /**
     * Establece el panel del título.
     *
     * @param jpTitle el nuevo panel del título
     */
    public void setJpTitle(JPanel jpTitle) {
        this.jpTitle = jpTitle;
    }


    /**
     * Obtiene la etiqueta del título.
     *
     * @return la etiqueta del título
     */
    public JLabel getJl_Title() {
        return jl_Title;
    }


    /**
     * Establece la etiqueta del título.
     *
     * @param jl_Title la nueva etiqueta del título
     */
    public void setJl_Title(JLabel jl_Title) {
        this.jl_Title = jl_Title;
    }


    /**
     * Obtiene la etiqueta del campo de usuario.
     *
     * @return la etiqueta del campo de usuario
     */
    public JLabel getJl_User() {
        return jl_User;
    }


    /**
     * Establece la etiqueta del campo de usuario.
     *
     * @param jl_User la nueva etiqueta del campo de usuario
     */
    public void setJl_User(JLabel jl_User) {
        this.jl_User = jl_User;
    }


    /**
     * Obtiene la etiqueta del campo de contraseña.
     *
     * @return la etiqueta del campo de contraseña
     */
    public JLabel getJl_Pass() {
        return jl_Pass;
    }


    /**
     * Establece la etiqueta del campo de contraseña.
     *
     * @param jl_Pass la nueva etiqueta del campo de contraseña
     */
    public void setJl_Pass(JLabel jl_Pass) {
        this.jl_Pass = jl_Pass;
    }


    /**
     * Obtiene el campo de texto para el nombre de usuario.
     *
     * @return el campo de texto del usuario
     */
    public JTextField getjTxT_User() {
        return jTxT_User;
    }


    /**
     * Establece el campo de texto para el nombre de usuario.
     *
     * @param jTxT_User el nuevo campo de texto del usuario
     */
    public void setjTxT_User(JTextField jTxT_User) {
        this.jTxT_User = jTxT_User;
    }


    /**
     * Obtiene el campo de contraseña.
     *
     * @return el campo de contraseña
     */
    public JPasswordField getj_Pass() {
        return j_Pass;
    }


    /**
     * Establece el campo de contraseña.
     *
     * @param j_Pass el nuevo campo de contraseña
     */
    public void setJ_Pass(JPasswordField j_Pass) {
        this.j_Pass = j_Pass;
    }


    /**
     * Obtiene el botón de login.
     *
     * @return el botón de login
     */
    public JButton getJb_Login() {
        return jb_Login;
    }


    /**
     * Establece el botón de login.
     *
     * @param jb_Login el nuevo botón de login
     */
    public void setJb_Login(JButton jb_Login) {
        this.jb_Login = jb_Login;
    }


    /**
     * Obtiene el botón de crear usuario.
     *
     * @return el botón de crear usuario
     */
    public JButton getJb_Create_User() {
        return jb_Create_User;
    }


    /**
     * Establece el botón de crear usuario.
     *
     * @param jb_Create_User el nuevo botón de crear usuario
     */
    public void setJb_Create_User(JButton jb_Create_User) {
        this.jb_Create_User = jb_Create_User;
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
     * Obtiene el panel del botón de login.
     *
     * @return el panel del botón de login
     */
    public JPanel getJpLoginButton() {
        return jpLoginButton;
    }


    /**
     * Establece el panel del botón de login.
     *
     * @param jpLoginButton el nuevo panel del botón de login
     */
    public void setJpLoginButton(JPanel jpLoginButton) {
        this.jpLoginButton = jpLoginButton;
    }


    /**
     * Obtiene el panel del botón de crear usuario.
     *
     * @return el panel del botón de crear usuario
     */
    public JPanel getJpCreateButton() {
        return jpCreateButton;
    }


    /**
     * Establece el panel del botón de crear usuario.
     *
     * @param jpCreateButton el nuevo panel del botón de crear usuario
     */
    public void setJpCreateButton(JPanel jpCreateButton) {
        this.jpCreateButton = jpCreateButton;
    }


    /**
     * Obtiene el panel del campo de usuario.
     *
     * @return el panel del campo de usuario
     */
    public JPanel getJpUser() {
        return jpUser;
    }


    /**
     * Establece el panel del campo de usuario.
     *
     * @param jpUser el nuevo panel del campo de usuario
     */
    public void setJpUser(JPanel jpUser) {
        this.jpUser = jpUser;
    }


    /**
     * Obtiene el panel del campo de contraseña.
     *
     * @return el panel del campo de contraseña
     */
    public JPanel getJpPass() {
        return jpPass;
    }


    /**
     * Establece el panel del campo de contraseña.
     *
     * @param jpPass el nuevo panel del campo de contraseña
     */
    public void setJpPass(JPanel jpPass) {
        this.jpPass = jpPass;
    }


    /**
     * Obtiene el panel vacío para espaciado.
     *
     * @return el panel vacío
     */
    public JPanel getJpEmpty() {
        return jpEmpty;
    }


    /**
     * Establece el panel vacío para espaciado.
     *
     * @param jpEmpty el nuevo panel vacío
     */
    public void setJpEmpty(JPanel jpEmpty) {
        this.jpEmpty = jpEmpty;
    }
}

