package app.Clases;
/**
* Clase que representa un usuario en la aplicación TennisFantasy. Contiene
* información como el identificador único, el nombre del usuario y su
* presupuesto.
*/
public class Usuario {
	/** Identificador único del usuario. */
	private int idUsuario;
	/** Nombre del usuario. */
	private String nombreUsuario;
	/** Presupuesto disponible del usuario. */
	private int presupuesto;
	/**
	 * Constructor por defecto de la clase Usuario.
	 */
	public Usuario() {
	}
	/**
	 * Constructor que inicializa un objeto Usuario con todos sus atributos.
	 *
	 * @param idUsuario     el identificador único del usuario
	 * @param nombreUsuario el nombre del usuario
	 * @param presupuesto   el presupuesto disponible del usuario
	 */
	public Usuario(int idUsuario, String nombreUsuario, int presupuesto) {
		this.idUsuario = idUsuario;
		this.nombreUsuario = nombreUsuario;
		this.presupuesto = presupuesto;
	}
	/**
	 * Obtiene el identificador único del usuario.
	 *
	 * @return el identificador del usuario
	 */
	public int getIdUsuario() {
		return idUsuario;
	}
	/**
	 * Establece el identificador único del usuario.
	 *
	 * @param idUsuario el nuevo identificador del usuario
	 */
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	/**
	 * Obtiene el nombre del usuario.
	 *
	 * @return el nombre del usuario
	 */
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	/**
	 * Establece el nombre del usuario.
	 *
	 * @param nombreUsuario el nuevo nombre del usuario
	 */
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	/**
	 * Obtiene el presupuesto del usuario.
	 *
	 * @return el presupuesto del usuario
	 */
	public int getPresupuesto() {
		return presupuesto;
	}
	/**
	 * Establece el presupuesto del usuario.
	 *
	 * @param presupuesto el nuevo presupuesto del usuario
	 */
	public void setPresupuesto(int presupuesto) {
		this.presupuesto = presupuesto;
	}
}



