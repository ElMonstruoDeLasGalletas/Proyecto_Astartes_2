package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;

import java.util.ArrayList;

public class Personaje1 extends PersonajePrincipal{
	
	//Atributos
	
	private String armadura;

	public Personaje1(String nombre, int vida, String arma1,
			ArrayList<Escenario> listaEscenarios, String armadura) {
		super(nombre, vida, arma1, listaEscenarios);
		this.armadura=armadura;
		
	}

	/**
	 * @return the armadura
	 */
	public String getArmadura() {
		return armadura;
	}

	/**
	 * @param armadura the armadura to set
	 */
	public void setArmadura(String armadura) {
		this.armadura = armadura;
	}
	public String toString() {
		//El método toString, por definición, tiene que retornar un String
		//con todos los atributos. Los de esta clase y los de la clase padre
		//Luego, puedo llamar o invocar al toString de la clase Avion con el super
		return "\nAño de fabricación:"+this.getArmadura()+super.toString();
	}
}
