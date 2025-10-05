package utad.dso.tema3;
//Estrategia 1
public class CapTextFormatter implements TextFormatter {
	@Override
	public void format(String text) {
		System.out.println(text.toUpperCase());
	}

}
