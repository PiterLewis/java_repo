package utad.dso.poo.tema1;

public class Engine {
	
	private String tipo;
	
	public Engine(String tipo) {
		this.tipo = tipo;
	}
	
	public void encender() {
		System.out.println(tipo + "encendido");
	}
	
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Engine [tipo=" + tipo + "]";
	}
	
}
