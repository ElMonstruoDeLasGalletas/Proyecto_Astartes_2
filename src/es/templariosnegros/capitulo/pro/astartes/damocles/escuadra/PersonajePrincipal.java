package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;

import java.util.ArrayList;

public class PersonajePrincipal{
	
	//Atributos
	
		private String nombre;
		private int vida;
		private String arma1;
		private ArrayList<Escenario> listaEscenarios;
		
		
		public PersonajePrincipal(String nombre, int vida, String arma1,
				ArrayList<Escenario> listaEscenarios) {

			this.nombre = nombre;
			this.vida = vida;
			this.arma1 = arma1;
			this.listaEscenarios = listaEscenarios;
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
		 * @return the vida
		 */
		public int getVida() {
			return vida;
		}


		/**
		 * @param vida the vida to set
		 */
		public void setVida(int vida) {
			this.vida = vida;
		}


		/**
		 * @return the arma1
		 */
		public String getArma1() {
			return arma1;
		}


		/**
		 * @param arma1 the arma1 to set
		 */
		public void setArma1(String arma1) {
			this.arma1 = arma1;
		}


		/**
		 * @return the listaEscenarios
		 */
		public ArrayList<Escenario> getListaEscenarios() {
			return listaEscenarios;
		}


		/**
		 * @param listaEscenarios the listaEscenarios to set
		 */
		public void setListaEscenarios(ArrayList<Escenario> listaEscenarios) {
			this.listaEscenarios = listaEscenarios;
		}
		
		public String toString() {
			return "Nombre: "+ this.getNombre()+ "\n"+"Vida: " + this.getVida() +"\n"+"Arma Principal: "+ this.getArma1()
			+"\n";
		
		}	
		public void quitarVida1(int i) {
			this.vida=this.vida-i;
			
			
		}
		public void ponerVida1(int i) {
			this.vida=this.vida-i;
			
			
		}
		public Milagro ponerVida(int i) {
			this.vida=this.vida+i;
			return null;
		}
		public Milagro quitarVida(int i) {
			this.vida=this.vida-i;
			return null;
			
			
		}
}
