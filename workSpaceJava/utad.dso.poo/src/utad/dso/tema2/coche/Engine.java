package utad.dso.tema2.coche;

public class Engine {
	
	private String tipo;
	
	public Engine(String tipo) {
		this.tipo = tipo;
	}
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public void encender() {
		System.out.println("Se encendió el motor " + this.tipo);
	}

	@Override
	public String toString() {
		return tipo;
	}
	
	
	
}
