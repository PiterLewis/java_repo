package utad.dso.poo.tema1.ejercicio1;

public class FormaDeJuego {
	
	public static void muestraFigura() {
		System.out.println("Figura : ");
	}
	public static void main(String[] args) {
		FormaDeJuego figura = new PiezaDeJuego();
		PiezaDeJuego pieza = (PiezaDeJuego) figura;
		
		FormaDeJuego.muestraFigura();
		pieza.muevePieza();
		
	}
}
