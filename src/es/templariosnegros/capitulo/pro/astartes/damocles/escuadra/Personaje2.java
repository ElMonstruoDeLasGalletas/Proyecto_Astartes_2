package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;

import java.util.ArrayList;

public class Personaje2 extends PersonajePrincipal {
	
	//Atributos
	
	
	private ArrayList<Milagro> listaMilagros;

	public Personaje2(String nombre, int vida, String arma1, ArrayList<Escenario> listaEscenarios,
			ArrayList<Milagro> listaMilagros) {
		super(nombre, vida, arma1, listaEscenarios);
		this.listaMilagros = listaMilagros;
	}

	/**
	 * @return the listaMilagros
	 */
	public ArrayList<Milagro> getListaMilagros() {
		return listaMilagros;
	}

	/**
	 * @param listaMilagros the listaMilagros to set
	 */
	public void setListaMilagros(ArrayList<Milagro> listaMilagros) {
		this.listaMilagros = listaMilagros;
	}
	
	public String toString() {
		return "Milagro: "+ this.getListaMilagros();
	
	
	}
	
}
