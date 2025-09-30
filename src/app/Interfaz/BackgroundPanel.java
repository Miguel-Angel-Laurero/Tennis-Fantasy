package app.Interfaz;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 * Clase que extiende {@code JPanel} para mostrar una imagen de fondo en la
 * interfaz gráfica. La imagen se escala automáticamente para ajustarse al
 * tamaño del panel.
 */
public class BackgroundPanel extends JPanel {

    /**
     * La imagen de fondo que se dibujará en el panel.
     */
    private Image backgroundImage;

    /**
     * Constructor que carga la imagen de fondo desde los recursos de la aplicación.
     */
    public BackgroundPanel() {
        try {
            backgroundImage = new ImageIcon(getClass().getResource("/img/supertennis.jpg")).getImage();
        } catch (Exception e) {
            System.out.println("No se pudo cargar la imagen de fondo.");
        }
    }

    /**
     * Dibuja el componente, mostrando la imagen de fondo escalada al tamaño del
     * panel.
     *
     * @param g el contexto gráfico utilizado para dibujar el componente
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

