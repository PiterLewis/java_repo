package utad.dso.tema3;
//Estrategia 2
public class LowerTextFormatter implements TextFormatter{
	
	@Override 
	public void format(String text) {
		System.out.println(text.toLowerCase());
	}
	
}
