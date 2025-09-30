/**
 * La clase {@code Jugador} representa un jugador en el sistema, con atributos como
 * identificador, nombre, apellidos, género, nacionalidad, número de trofeos, precio,
 * identificador de patrocinador e identificador de entrenador.
 * Proporciona constructores para inicializar un jugador y métodos getter y setter
 * para acceder y modificar sus atributos.
 */
package app.Clases;

/**
 * Clase que modela un jugador con sus características principales.
 */
public class Jugador {
    /** Identificador único del jugador. */
    private int idJugador;

    /** Nombre del jugador. */
    private String nombre;

    /** Apellidos del jugador. */
    private String apellidos;

    /** Género del jugador. */
    private String genero;

    /** Nacionalidad del jugador. */
    private String nacionalidad;

    /** Número de trofeos obtenidos por el jugador. */
    private int trofeos;

    /** Precio o valor del jugador. */
    private int precio;

    /** Identificador del patrocinador asociado al jugador. */
    private int idPatrocinador;

    /** Identificador del entrenador asociado al jugador. */
    private int idEntrenador;

    /**
     * Constructor por defecto que crea una instancia de {@code Jugador} sin inicializar sus atributos.
     */
    public Jugador() {
    }

    /**
     * Constructor que inicializa todos los atributos de un {@code Jugador}.
     *
     * @param idJugador Identificador único del jugador.
     * @param nombre Nombre del jugador.
     * @param apellidos Apellidos del jugador.
     * @param genero Género del jugador.
     * @param nacionalidad Nacionalidad del jugador.
     * @param trofeos Número de trofeos obtenidos.
     * @param precio Valor o precio del jugador.
     * @param idPatrocinador Identificador del patrocinador.
     * @param idEntrenador Identificador del entrenador.
     */
    public Jugador(int idJugador, String nombre, String apellidos, String genero, String nacionalidad, int trofeos,
            int precio, int idPatrocinador, int idEntrenador) {
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
        this.trofeos = trofeos;
        this.precio = precio;
        this.idPatrocinador = idPatrocinador;
        this.idEntrenador = idEntrenador;
    }

    /**
     * Obtiene el identificador único del jugador.
     *
     * @return El identificador del jugador.
     */
    public int getIdJugador() {
        return idJugador;
    }

    /**
     * Establece el identificador único del jugador.
     *
     * @param idJugador El nuevo identificador del jugador.
     */
    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return El nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del jugador.
     *
     * @param nombre El nuevo nombre del jugador.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene los apellidos del jugador.
     *
     * @return Los apellidos del jugador.
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Establece los apellidos del jugador.
     *
     * @param apellidos Los nuevos apellidos del jugador.
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Obtiene el género del jugador.
     *
     * @return El género del jugador.
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Establece el género del jugador.
     *
     * @param genero El nuevo género del jugador.
     */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * Obtiene la nacionalidad del jugador.
     *
     * @return La nacionalidad del jugador.
     */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /**
     * Establece la nacionalidad del jugador.
     *
     * @param nacionalidad La nueva nacionalidad del jugador.
     */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     * Obtiene el número de trofeos del jugador.
     *
     * @return El número de trofeos.
     */
    public int getTrofeos() {
        return trofeos;
    }

    /**
     * Establece el número de trofeos del jugador.
     *
     * @param trofeos El nuevo número de trofeos.
     */
    public void setTrofeos(int trofeos) {
        this.trofeos = trofeos;
    }

    /**
     * Obtiene el precio o valor del jugador.
     *
     * @return El precio del jugador.
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Establece el precio o valor del jugador.
     *
     * @param precio El nuevo precio del jugador.
     */
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    /**
     * Obtiene el identificador del patrocinador asociado al jugador.
     *
     * @return El identificador del patrocinador.
     */
    public int getIdPatrocinador() {
        return idPatrocinador;
    }

    /**
     * Establece el identificador del patrocinador asociado al jugador.
     *
     * @param idPatrocinador El nuevo identificador del patrocinador.
     */
    public void setIdPatrocinador(int idPatrocinador) {
        this.idPatrocinador = idPatrocinador;
    }

    /**
     * Obtiene el identificador del entrenador asociado al jugador.
     *
     * @return El identificador del entrenador.
     */
    public int getIdEntrenador() {
        return idEntrenador;
    }

    /**
     * Establece el identificador del entrenador asociado al jugador.
     *
     * @param idEntrenador El nuevo identificador del entrenador.
     */
    public void setIdEntrenador(int idEntrenador) {
        this.idEntrenador = idEntrenador;
    }
}