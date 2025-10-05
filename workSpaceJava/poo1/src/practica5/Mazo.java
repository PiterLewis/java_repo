package practica5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazo {

	public static final Integer MAX_CARTAS = 40;
	private Integer posicionActual;
	private List<Carta> cartas;
	//constructor
	public Mazo(){
		this.cartas= new ArrayList<Carta>(); 
		this.posicionActual=0;
		this.crearPalo(Palo.OROS,cartas.size()+1);
		this.crearPalo(Palo.COPAS,cartas.size()+1);
		this.crearPalo(Palo.ESPADAS,cartas.size()+1);
		this.crearPalo(Palo.BASTOS,cartas.size()+1);
	}

	@Override
	public String toString() {
		return "Mazo [posicionActual=" + posicionActual + ", cartas=" + cartas + "]";
	}

	//crea y añade al mazo todas las cartas de un mismo palo
	private void crearPalo(Palo palo, Integer posicionEnMazo){

		for(int i=Carta.MIN_CARTA_NUM;i<=Carta.MAX_CARTA_NUM;i++,posicionEnMazo++){
			//Carta carta= new Carta(i,palo,posicionEnMazo);
			this.cartas.add(new Carta(i,palo,posicionEnMazo));// añade estas cartas a la lista recordar el .add
		}

		for(int j= Carta.MIN_CARTA_FIG;j<=Carta.MAX_CARTA_FIG;j++, posicionEnMazo++) {
			this.cartas.add(new Carta(j,palo,posicionEnMazo));
		}

	}
	//barajar las cartas, darles a cada una una posición aleatoria
	public void barajar() {

		//Tarea 1 asigno en posicion valida el valor  -1

		for(int i= 0;i<cartas.size();i++) {
			cartas.get(i).setPosicionEnMazo(-1);
		}
		//Tarea 2 asignar valor aleatorio entre 1 y 40 que no haya sido previamente ocupado

		for(int j= 0;j<cartas.size();j++) {
			cartas.get(j).setPosicionEnMazo(this.asignaPosicion());
		}

		//Tarea 3 se ordenan las cartas en la lista según su posicionEnMazo
		Collections.sort(this.cartas);
	}
	//busca una posición aún no ocupada en la lista de cartas para cada
	//carta
	private Integer asignaPosicion() {
		int posicion = 0;

		do {
			posicion=(int)(Math.random()*this.cartas.size()+1);
		}while(posicionOcupada(posicion));

		return posicion;//devuelve la posición en la que estará la carta
	}
	//comprueba si ya existe otra carta con la posicionEnMazo pasada como
	//parámetro (de ser así devuelve true)
	private boolean posicionOcupada(Integer posicionEnMazo) {
		boolean resultado = false;

		for(int i=0;i<cartas.size();i++) {
			if(this.cartas.get(i).getPosicionEnMazo().equals(posicionEnMazo)) {
				resultado=true;
			}
		}

		return resultado;
	}
	//comprueba cuantas cartas quedan sin repartir
	public Integer cartasDisponibles(){
		return cartas.size()-this.posicionActual;
	}
	//devuelve la siguiente carta en el mazo
	public Carta siguienteCarta() {
		Carta siguiente = null;
		if(this.cartasDisponibles()==0){
			System.out.println("No quedan mas cartas en la baraja");
		}else {
			siguiente=this.cartas.get(this.posicionActual++);
		}
		return siguiente;
	}

	//devuleve una lista con las tantas cartas como se solicitase
	//o devuleve null si ya no quedan cartas suficientes para devolver
	public List<Carta> darCartas(Integer numCartas){
		List<Carta> cartasSolicitadas = null;
		if(numCartas>this.cartasDisponibles()) {
			System.out.println("No hay suficientes cartas en la baraja");
		}else {
			cartasSolicitadas= new ArrayList<Carta>();
			for(int i=0;i<numCartas;i++) {
				cartasSolicitadas.add(this.siguienteCarta());
			}
		}
		return cartasSolicitadas;
	}
	//muestra las cartas que ya han salido (las que están desde la primera
	//posición de la lista hasta la anterior a la que apunta posiconActual)
	public void cartasMonton(){
		if(this.posicionActual==0) {
			System.out.println("Aun no se ha repartido ninguna carta");
		}else {
			for(int i=0;i<this.posicionActual;i++) {
				System.out.println(this.cartas.get(i));
			}	
		}
	}
	//muestra las cartas que aun no han salido (las que están desde la
	//posición que indica poscionActual hasta el final de la baraja
	public void mostrarBaraja(){
		for(int i=this.posicionActual;i<this.cartas.size();i++) {
			System.out.println(this.cartas.get(i));
		}	
	}
	//getters y setters
	public Integer getPosicionActual() {
		return this.posicionActual;
	}
	public void setPosicionActual(Integer posicionActual) {
		this.posicionActual = posicionActual;
	}
	public List<Carta> getCartas() {
		return this.cartas;
	}
	public void setCartas(List<Carta> cartas) {
		this.cartas = cartas;
	}
	//comprueba el correcto funcionamiento de los métodos anteriores
	public void testMazo() {
		this.mostrarBaraja();
		System.out.println("Barajamos las cartas");
		this.barajar();
		this.mostrarBaraja();
		System.out.println("Cartas disponibles: " +
				this.cartasDisponibles());
		System.out.println("Damos 5 cartas a un jugador");
		List<Carta> reparto1 = this.darCartas(5);
		for(int i=0; i<reparto1.size(); i++) {
			System.out.println(reparto1.get(i));
		}
		System.out.println("Cartas disponibles: " +
				this.cartasDisponibles());
		System.out.println("Mostramos las cartas no repartidas");
		this.mostrarBaraja();
		System.out.println("Sacamos una carta para un jugador" +
				this.darCartas(1));
		System.out.println("Mostramos las 6 cartas que ya han salido");
		this.cartasMonton();
		this.darCartas(this.cartasDisponibles());
		this.mostrarBaraja();
	}
	public static void main(String[] args) {
		Mazo mazo = new Mazo();
		mazo.testMazo();
	}











}