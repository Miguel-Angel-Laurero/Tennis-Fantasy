/**
 * La clase {@code KeyPressed} implementa la interfaz {@code KeyListener} para manejar
 * eventos de teclado en la interfaz de usuario, específicamente en la ventana de login.
 * Permite procesar la acción de presionar la tecla "Enter" para iniciar sesión.
 */
package app.Interfaz;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import app.Clases.TorneoService;
import app.Clases.UsuarioService;

/**
 * Clase que gestiona los eventos de teclado para la ventana de login.
 */
public class KeyPressed implements KeyListener {
    
    /**
     * Instancia de {@code UsuarioService} para interactuar con la lógica de autenticación
     * en la base de datos.
     */
    private final UsuarioService usuarioService;
    
    /**
     * Referencia a la ventana de login ({@code VentanaLogin}) para acceder a sus componentes.
     */
    private VentanaLogin vLogin;
    
    /**
     * Constructor que inicializa el listener con una instancia de {@code VentanaLogin}
     * y crea una nueva instancia de {@code UsuarioService}.
     *
     * @param vLogin La ventana de login asociada a este listener.
     */
    public KeyPressed(VentanaLogin vLogin) {
        this.usuarioService = new UsuarioService();
        this.vLogin = vLogin;
    }
    
    /**
     * Método que se ejecuta cuando se escribe una tecla. Actualmente no implementa ninguna acción.
     *
     * @param e El evento de teclado generado.
     */
    @Override
    public void keyTyped(KeyEvent e) {
        // No implementado
    }
    
    /**
     * Método que se ejecuta cuando se presiona una tecla. Procesa la tecla "Enter"
     * para realizar el login del usuario obteniendo las credenciales desde los campos
     * de texto de la ventana de login.
     *
     * @param e El evento de teclado generado.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_ENTER:
                // Obtiene el nombre de usuario del campo de texto
                String user = vLogin.getjTxT_User().getText();
                // Obtiene la contraseña del campo de contraseña
                String pass = new String(vLogin.getj_Pass().getPassword());
                System.out.println(pass);
                // Llama al método de login en UsuarioService
                usuarioService.LoginUsuario(usuarioService.conexion, user, pass, vLogin);
                break;
        }
    }
    
    /**
     * Método que se ejecuta cuando se libera una tecla. Actualmente no implementa ninguna acción.
     *
     * @param e El evento de teclado generado.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        // No implementado
    }
}