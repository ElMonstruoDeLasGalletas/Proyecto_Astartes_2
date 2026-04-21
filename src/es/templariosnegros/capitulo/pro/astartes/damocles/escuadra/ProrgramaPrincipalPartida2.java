package es.templariosnegros.capitulo.pro.astartes.damocles.escuadra;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class ProrgramaPrincipalPartida2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		//ArrayList con lista de escenarios
		
		ArrayList<Escenario> listaEscenarios = new ArrayList<Escenario>();
		
		Escenario BosqueInicial = new Escenario ("BosqueInicial", "Retirarte", "Avanzar", "");
		Escenario CaminoPrincipal = new Escenario ("Camino Principal", "Observar ruinas", "Retirar maleza", "Avanzar" );
		Escenario GranArbol = new Escenario ("Gran Arbol", "Trepar árbol", "Descansar", "Avanzar");
		Escenario EntradaClaro = new Escenario("EntradaClaro", "Leer", "Marcharte", "Avanzar");
		Escenario Claro = new Escenario ("Claro", "Observar","Atacar", "Defenderte");
		
		//ArrayList con lista de milagros
		
		ArrayList<Milagro> listaMilagros = new ArrayList<Milagro>();
		
		Milagro Recuperacion = new Milagro("Recuperación", "Te curas todas tus heridas");
		Milagro Destruccion = new Milagro("Destrucción", "Tus pecados te queman el alma");
		Milagro Invocacion = new Milagro("Invocación", "Invocas la risa de un mono");
		
		// Lista predefinida con milagros posibles
		
        List<Milagro> listaMilagrosAleatorios = new ArrayList<>();
        listaMilagrosAleatorios.add(Recuperacion);
        listaMilagrosAleatorios.add(Destruccion);
        listaMilagrosAleatorios.add(Invocacion);	
		listaMilagros.add(Recuperacion);
		listaMilagros.add(Destruccion);
		listaMilagros.add(Invocacion);
		
		//Personajes jugables
		
		Personaje1 Ircarion = new Personaje1("Ircarion Piel de Acero", 20, "Espadon a dos manos", listaEscenarios, "Armadura de placas desgastada");
		
		Personaje2 Helga = new Personaje2("Helga la Penitente", 10, "Maza y Reliquia", listaEscenarios, listaMilagros);
		
		Recuperacion = Helga.ponerVida(10);
		Destruccion = Helga.quitarVida(3);
		
		//Marcadores de interacción
		
		boolean ruinasObservadas = false;
		boolean haDescansado = false;
		
		System.out.println("Hace mucho tiempo, en un lugar y tiempo distinto, gobernaba la oscuridad. Los humanos eran relegados a la profundidad"
				+"\n"+ "de las tinieblas en el interior de la oscura y fría tierra. Solo algunos elegidos decidian salir y enfrentarse al destino"
				+"\n"+ "en busca de esperanza, libertad o riquezas.");
		
		sc.nextLine();
		
		System.out.println("Eres uno o una de esos elegidos:"
				+ "\n"+ "Ircarion Piel de Acero. Un otrora caballero de la Orden de la Sangre Errante. Porta una armadura de placas desgastada y un espadón a 2 manos. Fuerza bruta."
				+ "\n"+ "Helga la Penitente. Una excomulgada hermana del culto de Las Olvidadas. Porta una maza a una mano y la Reliquia del Imperterrimo");
		
		sc.nextLine();
		
		System.out.println("Escoge: Ircarion o Helga");
		String eleccion;
		do { 
				eleccion = sc.nextLine();
				switch(eleccion) {
					case "Helga": {
						System.out.println("Has elegido a: "+ eleccion);
						break;
						}
					case "Ircarion": {
						System.out.println("Has elegido a: "+ eleccion);
						sc.nextLine();
						System.out.println("Llevas horas caminando por el bosque desde que saliste de la cueva. Árboles de 30 metros, más antiguos que la raza humana, tapan el cielo con sus"
								+ "\n" + "largas ramas y frondosas hojas verde oscuro. El suelo, lleno de aspera hierba y hojas secas del tamaño de tu espada,"
								+ "\n" + "dificultan la travesía. Tu vieja armadura se queja y rechina con cada paso. Y tus viejos huesos también.");
						sc.nextLine();
						System.out.println("Tras un tiempo caminando, por fin lo divisas. Un arco de oscura piedra gigante como la noche se alza ante tí."
								+ "\n" + "Escrito en la piedra por toda su estructura se lee 'Pasado este límite, aguarda... (las letras han sido erosionadas por el tiempo),"
								+ "\n" + "...solo aquellos sin corazón y respeto cruzarán, y hallarán su muerte'.");
						sc.nextLine();
						System.out.println("¿Qué haces?");
						
						do {
							System.out.println("-------------------------------------------------------------");
							MostrarElecciones(BosqueInicial);
							System.out.println("-------------------------------------------------------------");
							eleccion = sc.nextLine();
							switch(eleccion) {
								case "Retirarte": {
									System.out.println("Puede que seas un viejo caballero, pobre y cansado. Pero tienes corazón y respeto por lo antiguo"
											+ "\n"+ "Cuando estás a punto de girarte e irte recuerdas por qué estás aquí, tu mujer y tu hija. Saliste en busca de"
											+ "\n"+ "riqueza por ellas. Hace meses que no comen. Si para ello tienes que tragar tu corazón y orgullo...que así sea.");
									break;
								}
								case "Avanzar": {
									System.out.println("Con paso firme y tocando el mechón de pelo de tu hija que llevas colgado al cuello, atraviesas el antiguo arco.");
									sc.nextLine();
									System.out.println("El camino se estrecha entre los arbóles y unas extrañas ruinas de piedra, donde parece que hay algo pintado");
									
									do {
										System.out.println("-------------------------------------------------------------");
										MostrarElecciones(CaminoPrincipal);
										System.out.println("-------------------------------------------------------------");
										eleccion = sc.nextLine();
										switch(eleccion) {
											case "Observar ruinas": {
												if (ruinasObservadas) {
													System.out.println("Lo que ves en las piedras parece una especie de historia narrada en lengua antigua: 'describe lo que podría tratarse de un ocuro caballero"
															+ "\n" + "que vaga por una tierra oscura llena de peligros y monstruos. Con su gran espada va derrotando a todos y haciéndose más fuerte."
															+ "\n" + "Un día el caballero se encuentra con una bestia gigante, un gran lobo blanco. ");
													sc.nextLine();
													System.out.println("El enorme lobo se avalanza sobre el caballero y tiene lugar un duro enfrentamiento. Pese a la ferocidad de la criatura, el guerrero se hace con la victoria."
																	+ "\n" + "Después de derrotar al monstruo, investiga la cercanía y descubre algo insólito; la gran bestia no le atacó por alimentarse o matarle'. Parece que el "
																	+ "\n" + "resto de la historia debe estar en otra piedra");
							                    } else {
							                        System.out.println("La maleza te impide ver nada de lo que hay en las piedras.");
							                        ruinasObservadas = true;
							                    }
							                    break;
											}
											case "Retirar maleza": {
												System.out.println("Empiezas a quitar hojas, raíces y enredaderas. Lo despejas lo suficiente para poder mirar ahora lo que hay en ellas"
														+ "\n" + "No sin antes llevarte varios cortes...");
												sc.nextLine();
												System.out.println("Pierdes 3 de vida");
												Ircarion.quitarVida(3);
												System.out.println("Ahora que has retirado la maleza puedes observar las ruinas");
												sc.nextLine();
							                    ruinasObservadas = true;
												break;
											}
											case "Avanzar": {
												System.out.println("Sigues hacia adelante.");
												sc.nextLine();
												System.out.println("Al poco de estar caminando, aparece ante tí un gran árbol. Con un tronco marrón ceniza de unos 15 metros de grosor y una altura donde la vista no"
														+ "\n" + "te alcanza, lleno de grandes ramas y hojas. Y algo más. Parece que un fragmento de las piedras que viste anteriormente está sobre una de las ramas,"
														+ "\n" + "a unos 30 metros de altura.");
												do {
													System.out.println("-------------------------------------------------------------");
													MostrarElecciones(GranArbol);
													System.out.println("-------------------------------------------------------------");
													eleccion = sc.nextLine();
													switch(eleccion) {
														case "Trepar árbol": {
															System.out.println("Te pones a trepar el árbol");
									                        Random random = new Random();
									                        double probabilidad = random.nextDouble();
									                        if (probabilidad < 0.7) {
									                            System.out.println("Con esfuerzo y sudor, consigues llegar a la piedra en la rama y te dispones a leer su contenido");
									                            sc.nextLine();
									                            System.out.println("'Estaba defendiendo a su cría... Una pequeña bola de pelo blanca que se ocultaba tras unas ramitas tiritando de terror");
									                			sc.nextLine();
									                			System.out.println("Aquel oscuro caballero hizo algo que jamás habia hecho. Mostró piedad. Adoptó al cachorro y se lo llevo consigo"
									                			+ "\n" + "Lo cuidó, lo alimentó y se lo llevo a todas sus aventuras. Poco a poco se fue forjando una relación entre la pequeña bestia y eln espadachín"
									                			+ "\n" + "El oscuro caballero, fue ganando luz en su interior gracias al pequeño lobo. Ya no mataba sin miramientos, y si podía evitar un combate, lo hacía");
									                			sc.nextLine();
									                			System.out.println("Un día llegaron a una ciudad maldita, donde se decía aguardaba una terrible oscuridad. El Caballero y su peludo amigo se dispusieron "
									                			+ "\n" + "a liberar a esa ciudad del mal que la acontecía...' Parece que falta un último fragmento");
									                			sc.nextLine();
									                			System.out.println("Piensas en tu hija, y lo mucho que le gustará esta historia cuando vuelvas a casa (le encantan los animales). Con cuidado, bajas del gran árbol.");
									                        } else {
									                            System.out.println("Resbalas al intentar agarrarte a una de las ramas y caes contra el suelo");
									                            sc.nextLine();
									                            System.out.println("Pierdes 2 de vida");
									                            Ircarion.quitarVida(2);
															break;
									                        }
														}
														case "Descansar":
										                    if (!haDescansado) {
										                        System.out.println("Enciendes un pequeño fuego, te recuestas sobre el gran árbol, apoyas tu espadón, coges el mechón de pelo de tu hija entre los dedos y te olvidas por un momento de todo.");
										                        sc.nextLine();
										                        System.out.println("Te despiertas de golpe. El fuego ya se ha apagado y no sabes cuanto tiempo ha pasado, pero te encuentras mucho mejor.");
										                        Ircarion.ponerVida(5);
										                        haDescansado = true;
										                    } else {
										                        System.out.println("Ya has descansado suficiente, tienes trabajo que hacer.");
										                    }
										                    break;
														case "Avanzar": {
															System.out.println("Sigues tu camino.");
															sc.nextLine();
															System.out.println("Pasado el enorme árbol, tus pasos te llevan la entrada de una especie de claro. Una figura encapuchada, con una túnica roída se interpone entre el claro y tú"
																	+ "\n" + "Con una profunda pero suave voz, que bien podría ser un susurro, se dice 'Guerrero, estás a punto de entrar en un lugar sagrado. Da media vuelta y vive. O entra  "
																	+ "\n" + "y encuentra tu fin. Antes de que tomes tu decisión, lee la última inscripción");
															do {
																System.out.println("-------------------------------------------------------------");
																MostrarElecciones(EntradaClaro);
																System.out.println("-------------------------------------------------------------");
																eleccion = sc.nextLine();
																switch(eleccion) {
																	case "Marcharte": {
																		System.out.println("Sabes en tu interior que seguir hacia delante no es lo más correcto. Quieres volver con tu mujer y tu hija, abrazarlas y no soltaras."
																				+ "\n"+ "Pero sabes que eso no las alimentará, ni las servirá de nada cuando enfermen. No, debes seguir, aunque para ello pierdas tu alma.");
																		break;
																	}
																	case "Leer": {
																		System.out.println("Decides leer la última parte de la historia. 'El caballero de luz y su fiel amigo, tienen un combate feroz contra una oscuridad infinita."
																				+ "\n"+ "Juntos tienen un poder inmenso, pero la Oscuridad es demasiado poderosa y empiezan a perder la contienda. Tanto el guerrero como el lobo, tienen "
																				+ "\n"+ "graves heridas; uno tiene un brazo roto y otro ha perdido un ojo. Pero cada uno está dispuesto a morir por el otro, en una última batlla juntos.");
																		sc.nextLine();
																		System.out.println("Pero en ese momento, el caballero mira a su amigo y toma una decisión. Tira su espadón a la oscuridad y con las pocas fuerzas y su único brazo sano,"
																				+ "\n"+ "crea un campo de fuerza alrededor del lobo y lo empuja lejos de la ciudad maldita. El joven lobo forcejea, aulla, gime, llora... Mientras se aleja de su amigo"
																				+ "\n"+ "a gran velocidad.");
																		sc.nextLine();
																		System.out.println("La oscuridad entonces empieza a rodear al herido guerrero, ahora solo y desarmado. Pero el caballero, antaño oscuro y vacío, ahora sonrie y en su interior"
																				+ "\n"+ "ya no hay oscuridad, solo luz y felicidad. Este último acto de sacrificio, le llena más que cualquier victoria que ha tenido jamás; porque aunque su vida llega a su fin"
																				+ "\n"+ "ha podido salvar a su amigo de la muerte y la oscuridad. Aquel amigo que hace mucho tiempo, lo salvó a él de sí mismo.'");
																		break;
																	}
																	case "Avanzar": {
																		System.out.println("Entras al claro");
																		sc.nextLine();
																		System.out.println("Pasas al lado de la figura encapuchada y te adentras en el claro. Una zona redonda, libre de árboles y lleno de tumbas. Todo percibe un tono azulado debido a la luna."
																				+ "\n" + "Por doquier hay esqueletos con armadura y armas tiradas por el suelo. De las cientos de tumbas que hay te llama la atención una en especial: una gran tumba, rodeada de oro y"
																				+ "\n" + "un gran espadón clavado delante de la misma.");
																		sc.nextLine();
																		System.out.println("Mientras examinas de lejos el espadón, una sombra surca el cielo y cae pesadamente sobre la enorme tumba. Se trata de un lobo blanco descomunal, lleno de heridas y cicatrices,"
																				+ "\n" + "al cual además le falta un ojo. Lame la tumba y emite un fuerte aullido. Tras esto te mira por unos segundos y con la boca coge el espadón. Está avanzando hacia ti.");
																		
																		do {
																			System.out.println("-------------------------------------------------------------");
																			MostrarElecciones(Claro);
																			System.out.println("-------------------------------------------------------------");
																			eleccion = sc.nextLine();
																			switch(eleccion) {
																				case "Observar": {
																					System.out.println("El gran lobo blanco se está acercando a un paso cada vez mayor, con una espada en la boca que tiene tu tamaño. En un veloz movimiento, lo tienes encima.");
																					break;		
																				}
																				case "Defenderte": {
																					System.out.println("Te preparas para recibir el ataque y pones tu espadón entre tú y la bestia. Pero es muy rápido y sin que veas siquiera cómo, te hace varios cortes."
																							+ "\n" + "Este combate no lo ganaras defendiendote.");
																					sc.nextLine();
																					System.out.println("Pierdes 4 de vida");
																					Ircarion.quitarVida(5);
																					break;
																				}
																				case "Atacar": {
																					System.out.println("Cargas con tu espadón a dos manos y lanzas el ataque. Sorprendentemente el gran Lobo no esquiva el ataque y tu espada se clava en su costado."
																							+ "\n"+ "Pero eso no detiene su ataque, que hace que salgas volando contra una de las tumbas. El impacto te causa gran dolor, partiendote varias costillas");
																					sc.nextLine();
																					System.out.println("Cuando intentas recomponerte ya lo tienes encima. Tu espada yace en su costado clavada y no tienes más armas ni fuerzas para defenderte. Llevas la mano "
																							+ "\n"+ "a tu pecho y tocas por última vez el mechón de pelo de tu hija. Cierras los ojos y la visualizas, correteando y jugando tan alegre como siempre. Y con ese pensamiento"
																							+ "\n"+ "en mente aceptas tu final, sabiendo que en el fondo la has fallado...");
																					sc.nextLine();
																					System.out.println("De repente despiertas, el cuerpo te duele, sobre todo tus costillas. Pero no estás muerto. Y no estás en el cementerio. Estas en la entrada de la cueva por donde viniste al bosque."
																							+ "\n"+ "A tu lado hay una bolsa llena de oro. Miras hacia el interior del bosque y ves un reguero de sangre que se adentra, y a lo lejos, te parece ver una figura animal que te contempla "
																							+ "\n"+ "con un solo ojo brillante. Y por un breve instante ves una luz muy intensa a su lado, una figura que pareciese le está acariciando mientras tiene una sonrisa enorme en la cara.");
																					Ircarion.quitarVida(20);
																					break;
																				}
																			}
																		} //Cierre del do linea 230
																		while(Ircarion.getVida() >0);
																	}
																}	
															} //Cierre del do linea 195
															while(Ircarion.getVida() >0);
														}
													}
												} //Cierre del do linea 147
												while(Ircarion.getVida() >0);
											}
										}
									} //Cierre del do linea 109
									while(Ircarion.getVida() >0);
									//while (!eleccion.equals("Avanzar")); 
								}
							}	
						} //Cierre del do linea 92
						while(Ircarion.getVida() >0);
					}
				}
			} //Cierre del do linea 230
			while(Ircarion.getVida() >0);
			System.out.println("Gracias por jugar.");
			sc.close();
		} //Cierre del Main
	
	public static void MostrarElecciones(Escenario BosqueInicial) {
		System.out.println("Escoge una acción: "+ BosqueInicial.getEleccion1() +", "+BosqueInicial.getEleccion2()+ ", "+BosqueInicial.getEleccion3());
	}
	public static void MostrarElecciones2(Escenario CaminoPrincipal) {
		System.out.println("Escoge una acción: "+ CaminoPrincipal.getEleccion1() +", "+CaminoPrincipal.getEleccion2()+ ", "+CaminoPrincipal.getEleccion3());
	}
	public static void MostrarElecciones3(Escenario GranArbol) {
		System.out.println("Escoge una acción: "+ GranArbol.getEleccion1() +", "+GranArbol.getEleccion2()+ ", "+GranArbol.getEleccion3());
	}
	public static void MostrarElecciones4(Escenario EntradaClaro) {
		System.out.println("Escoge una acción: "+ EntradaClaro.getEleccion1() +", "+EntradaClaro.getEleccion2()+ ", "+EntradaClaro.getEleccion3());
	}
	public static void MostrarElecciones5(Escenario Claro) {
		System.out.println("Escoge una acción: "+ Claro.getEleccion1() +", "+Claro.getEleccion2()+ ", "+Claro.getEleccion3());
	}


} //Cierre del Programa Principal


