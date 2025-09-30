/**
 * La clase {@code Listener_Menus} implementa la interfaz {@code ActionListener} para manejar
 * los eventos de acción generados por los botones en la interfaz gráfica. Controla la navegación
 * entre diferentes paneles de la ventana principal, mostrando u ocultando paneles según el botón
 * presionado.
 */
package app.Interfaz;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 * Clase que gestiona los eventos de los botones del menú principal en la interfaz gráfica.
 */
public class Listener_Menus implements ActionListener {
    
    /**
     * Referencia a la ventana principal ({@code Ventana}) que contiene los paneles de la interfaz.
     */
    private Ventana v;
    
    /**
     * Constructor que inicializa el listener con una instancia de {@code Ventana}.
     *
     * @param v La ventana principal asociada a este listener.
     */
    public Listener_Menus(Ventana v) {
        super();
        this.v = v;
    }
    
    /**
     * Maneja los eventos de acción generados al presionar un botón en la interfaz.
     * Cambia la visibilidad de los paneles según el nombre del botón presionado.
     *
     * @param e El evento de acción generado por el botón.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton boton = (JButton) e.getSource();
        String opcion = boton.getName();
        
        switch (opcion) {
            case "Users":
                // Muestra el panel de usuarios y oculta el panel de botones
                v.getJpMain().add(v.getJp_Users(), BorderLayout.NORTH);
                v.getJpButtons().setVisible(false);
                v.getJp_Users().setVisible(true);
                break;
            case "Teams":
                // Muestra el panel de equipos y oculta el panel de botones
                v.getJpMain().add(v.getJp_Teams(), BorderLayout.NORTH);
                v.getJpButtons().setVisible(false);
                v.getJp_Teams().setVisible(true);
                break;
            case "Players":
                // Muestra el panel de jugadores y oculta el panel de botones
                v.getJpMain().add(v.getJp_Players(), BorderLayout.NORTH);
                v.getJpButtons().setVisible(false);
                v.getJp_Players().setVisible(true);
                break;
            case "Tournament":
                // Muestra el panel de torneos y oculta el panel de botones
                v.getJpMain().add(v.getJp_Tournament(), BorderLayout.NORTH);
                v.getJpButtons().setVisible(false);
                v.getJp_Tournament().setVisible(true);
                break;
            case "Back":
            case "Back2":
            case "Back3":
            case "Back4":
                // Vuelve al panel principal de botones y oculta los demás paneles
                v.getJpMain().add(v.getJpButtons(), BorderLayout.NORTH);
                v.getJpButtons().setVisible(true);
                v.getJp_Users().setVisible(false);
                v.getJp_Teams().setVisible(false);
                v.getJp_Players().setVisible(false);
                v.getJp_Tournament().setVisible(false);
                break;
        }
    }
}