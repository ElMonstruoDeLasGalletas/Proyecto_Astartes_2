package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;

public class Escenario {
	
	//Atributos
	
	private String nombre;
	private String eleccion1;
	private String eleccion2;
	private String eleccion3;
	
	//Constructor 
	
	public Escenario (String nombre, String eleccion1, String eleccion2, String eleccion3) {
		
		this.nombre=nombre;
		this.eleccion1=eleccion1;
		this.eleccion2=eleccion2;
		this.eleccion3=eleccion3;
		
		 //*Estaba defendiendo"
			//+ "\n" + "a su cría... Una pequeña bola de pelo blanca se ocultaba tras unas ramitas tiritando de terror");
			//sc.nextLine();
			//System.out.println("Aquel oscuro caballero hizo algo que jamás habia hecho. Mostró piedad. Adoptó al cachorro y se lo llevo consigo"
					//		+ "\n" + "Lo cuidó, lo alimentó"
					//		+ "\n" + "a su cría... Una pequeña bola de pelo blanca se ocultaba tras unas ramitas tiritando de terror");
		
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
	 * @return the eleccion1
	 */
	public String getEleccion1() {
		return eleccion1;
	}

	/**
	 * @param eleccion1 the eleccion1 to set
	 */
	public void setEleccion1(String eleccion1) {
		this.eleccion1 = eleccion1;
	}

	/**
	 * @return the eleccion2
	 */
	public String getEleccion2() {
		return eleccion2;
	}

	/**
	 * @param eleccion2 the eleccion2 to set
	 */
	public void setEleccion2(String eleccion2) {
		this.eleccion2 = eleccion2;
	}

	/**
	 * @return the eleccion3
	 */
	public String getEleccion3() {
		return eleccion3;
	}

	/**
	 * @param eleccion3 the eleccion3 to set
	 */
	public void setEleccion3(String eleccion3) {
		this.eleccion3 = eleccion3;
	}
	
	public String toString() {
		return ""+ this.getNombre()+ "\n"+ "Eleccion Camino 1:"+ this.getEleccion1()+ "\n"+
	"Eleccion Camino 2" + this.getEleccion2()+"\n"+"Eleccion Camino 3"+ this.getEleccion3()+ "\n";
	}

}