package app.Interfaz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que representa un diálogo modal para seleccionar un jugador para un
 * equipo en la aplicación TennisFantasy. Muestra una lista de jugadores con
 * imágenes en una cuadrícula, permitiendo al usuario seleccionar un jugador.
 */
public class SeleccionEquipo extends JDialog {

    /**
     * Nombre del jugador seleccionado.
     */
    private String selectedPlayer;

    /**
     * ID del jugador seleccionado.
     */
    private static int selectedPlayerId;

    /**
     * Constructor que inicializa el diálogo de selección de equipo.
     *
     * @param parent el frame padre sobre el cual se posiciona el diálogo
     */
    public SeleccionEquipo(Frame parent) {
        super(parent, "Selección de Equipo", true);
        initUI();
        setLocationRelativeTo(parent);
        setSize(800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    /**
     * Obtiene el nombre del jugador seleccionado.
     *
     * @return el nombre del jugador seleccionado
     */
    public String getSelectedPlayer() {
        return selectedPlayer;
    }

    /**
     * Establece el nombre del jugador seleccionado.
     *
     * @param selectedPlayer el nombre del jugador
     */
    public void setSelectedPlayer(String selectedPlayer) {
        this.selectedPlayer = selectedPlayer;
    }

    /**
     * Obtiene el ID del jugador seleccionado.
     *
     * @return el ID del jugador seleccionado
     */
    public int getSelectedPlayerId() {
        return selectedPlayerId;
    }

    /**
     * Establece el ID del jugador seleccionado.
     *
     * @param selectedPlayerId el ID del jugador
     */
    public void setSelectedPlayerId(int selectedPlayerId) {
        this.selectedPlayerId = selectedPlayerId;
    }

    /**
     * Inicializa la interfaz gráfica del diálogo, cargando los jugadores y sus
     * botones.
     */
    private void initUI() {
        JPanel buttonPanel = new JPanel(new GridLayout(9, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Lista de jugadores con ID, nombre y ruta de imagen
        String[][] players = { { "1", "Novak Djokovic", "/img/Djokovic.jpg" },
                { "2", "Rafael Nadal", "/img/Rafael_Nadal.jpg" }, { "3", "Roger Federer", "/img/Federer.jpg" },
                { "4", "Pete Sampras", "/img/PeteSampras.jpg" }, { "5", "Roy Emerson", "/img/Roy_Emerson.jpg" },
                { "6", "Rod Laver", "/img/Rod_Laver.jpg" }, { "7", "Björn Borg", "/img/Bjorn_Borg.jpg" },
                { "8", "Bill Tilden", "/img/Bill_Tilden.jpg" }, { "9", "Fred Perry", "/img/Fred_Perry.jpg" },
                { "10", "Ken Rosewall", "/img/Ken_Rosewall.jpg" }, { "11", "Jimmy Connors", "/img/Jimmy_Connors.jpg" },
                { "12", "Ivan Lendl", "/img/Ivan_Lendl.jpg" }, { "13", "Andre Agassi", "/img/Andre_Agassi.jpg" },
                { "14", "Richard Sears", "/img/Richard_Sears.jpg" },
                { "15", "William Renshaw", "/img/William_Renshaw.jpg" },
                { "16", "William Larned", "/img/William_Larned.jpg" },
                { "17", "René Lacoste", "/img/Rene_Lacoste.jpg" }, { "18", "Henri Cochet", "/img/Henri_Cochet.jpg" },
                { "19", "John Newcombe", "/img/John_Newcombe.jpg" }, { "20", "John McEnroe", "/img/John_McEnroe.jpg" },
                { "21", "Mats Wilander", "/img/Mats_Wilander.jpg" }, { "22", "Carlos Alcaraz", "/img/Alcaraz.jpg" },
                { "23", "Margaret Court", "/img/Margaret_Court.jpg" },
                { "24", "Serena Williams", "/img/Serena_Williams.jpg" },
                { "25", "Steffi Graf", "/img/Steffi_Graf.jpg" },
                { "26", "Helen Wills Moody", "/img/Helen_Wills_Moody.jpg" },
                { "27", "Chris Evert", "/img/Chris_Evert.jpg" },
                { "28", "Martina Navrátilová", "/img/Martina_Navratilova.jpg" },
                { "29", "Suzanne Lenglen", "/img/Suzanne_Lenglen.jpg" },
                { "30", "Billie Jean King", "/img/Billie_Jean_King.jpg" },
                { "31", "Maureen Connolly", "/img/Maureen_Connolly.jpg" },
                { "32", "Monica Seles", "/img/Monica_Seles.jpg" }, { "33", "Molla Mallory", "/img/Molla_Mallory.jpg" },
                { "34", "Evonne Goolagong Cawley", "/img/Evonne_Goolagong_Cawley.jpg" },
                { "35", "Justine Henin", "/img/Justine_Henin.jpg" },
                { "36", "Venus Williams", "/img/Venus_Williams.jpg" } };

        for (String[] player : players) {
            String idJugador = player[0];
            String nombreJugador = player[1];
            String imagen = player[2];

            ImageIcon icon = createScaledIcon(imagen, 100, 100);
            JButton boton = crearBotonEquipo(nombreJugador, icon);
            boton.setActionCommand(idJugador);

            boton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    selectedPlayer = nombreJugador;
                    selectedPlayerId = Integer.parseInt(e.getActionCommand());
                    System.out.println("Seleccionado: " + selectedPlayer + " (ID: " + selectedPlayerId + ")");
                    dispose();
                }
            });

            buttonPanel.add(boton);
        }

        JScrollPane scrollPane = new JScrollPane(buttonPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(scrollPane, BorderLayout.CENTER);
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

    /**
     * Crea un botón personalizado para un jugador con su nombre e imagen.
     *
     * @param nombre el nombre del jugador
     * @param icono  la imagen del jugador
     * @return un {@code JButton} configurado
     */
    private JButton crearBotonEquipo(String nombre, ImageIcon icono) {
        JButton boton = new JButton(nombre, icono);
        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);
        return boton;
    }

    /**
     * Devuelve el ID del jugador seleccionado tras cerrar el diálogo.
     *
     * @return el ID del jugador seleccionado
     */
    public static int devolverDatos() {
        return selectedPlayerId;
    }
}

