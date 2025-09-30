package app.Interfaz;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que extiende {@code JLabel} para crear una etiqueta personalizada con
 * un borde negro alrededor del texto. El texto se dibuja con un contorno para
 * mejorar su visibilidad en la interfaz gráfica.
 */
public class BorderedLabel extends JLabel {

    /**
     * Constructor que inicializa la etiqueta con el texto especificado y una fuente
     * predeterminada.
     *
     * @param text el texto que se mostrará en la etiqueta
     */
    public BorderedLabel(String text) {
        super(text);
        setFont(new Font("Arial", Font.BOLD, 24));
    }

    /**
     * Dibuja el componente, añadiendo un borde negro alrededor del texto y el texto
     * principal en el color de primer plano.
     *
     * @param g el contexto gráfico utilizado para dibujar el componente
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setFont(getFont());

        String text = getText();
        FontMetrics fm = g2.getFontMetrics();

        int x = 0;
        int y = fm.getAscent();

        // Dibujar borde (contorno)
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawString(text, x - 1, y - 1);
        g2.drawString(text, x + 1, y - 1);
        g2.drawString(text, x - 1, y + 1);
        g2.drawString(text, x + 1, y + 1);

        // Dibujar texto principal
        g2.setColor(getForeground());
        g2.drawString(text, x, y);

        g2.dispose();
    }
}

