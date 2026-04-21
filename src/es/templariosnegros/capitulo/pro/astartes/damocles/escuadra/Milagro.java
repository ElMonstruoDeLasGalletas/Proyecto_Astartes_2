package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;

public class Milagro {
	
	private String nombre;
	private String poder;
	
	public Milagro(String nombre, String poder) {
		this.nombre = nombre;
		this.poder = poder;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the poder
	 */
	public String getPoder() {
		return poder;
	}

	/**
	 * @param poder the poder to set
	 */
	public void setPoder(String poder) {
		this.poder = poder;
	}
	public String toString() {
		return ""+ this.getNombre()+ "\n"+ "Milagro:"+ this.getPoder();
	}

}
