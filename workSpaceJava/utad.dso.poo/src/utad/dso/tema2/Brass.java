package utad.dso.tema2;

public class Brass extends Wind implements ElectricSound{
	
	public void play(Note n) {
		System.out.println("Ejecutando");
	}
	//implementar metodos
	public void electricPlay(Note n) {
		System.out.println("TZZZZZzzzz");
		System.out.println("Brass.play()" + n);
	}
	

}
