package utad.dso.tema3;

public class TextEditor {
	private final TextFormatter textFormatter; //composicion
	
	//constructor por defecto
	public TextEditor() {
		this(new EchoFormatterStrategy()); 
		//le pasa al constructor 
	}
	public TextEditor(TextFormatter textFormatter) {
		this.textFormatter = textFormatter;
	}
	public void format(String text) {
		textFormatter.format(text); //pertenece a la clase de la interfaz.
	}
}
