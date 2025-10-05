package utad.dso.tema2;

public abstract class Instrument {
	public abstract void play(Note n);
	public String what() {
		return "Instrument"; 
	}
}
