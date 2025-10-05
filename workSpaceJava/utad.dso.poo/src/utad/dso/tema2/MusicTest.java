package utad.dso.tema2;

public class MusicTest {
	static void tune(Instrument instrument) {
		instrument.play(Note.DO);
		
		
	}
	static void tuneAll(Instrument[] instruments) {
		for(Instrument i: instruments) {
			tune(i);
		}
	}
	
	public static void main(String[] args) {
		//desde el array si no tenemos objetos directamente de Brass
		// no vamos a poder acceder al metodo electricplay salvo que
		// todos compartan el metodo electricPlay
		Instrument[] orchesta = { new Wind(), new Brass()};
		tuneAll(orchesta);
		Brass brass = new Brass();
		brass.electricPlay(Note.Re);
	}
}
