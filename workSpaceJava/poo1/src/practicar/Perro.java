package practicar;

public class Perro extends Animal{
	/* 
	Nos ahorramos mas atributos 
	si llamamos desde el constructor al super
	
	private String nombre;
	private Integer ID;
	*/
	
	public Perro(String nombre, Integer ID) {
		super(nombre, ID);
	}
	
	public void ladrar() {
		System.out.println(nombre + " hace WOOF WOOF");
	}
	
	public void morder() {
		System.out.println(nombre + " hace ÑAM ÑAM");
	}
	
	public void correr() {
		System.out.println(nombre + "---------------------🐓");
	}
	
	public void mostrarID() {
		System.out.println("El num de perrete es " + ID);
	}
}