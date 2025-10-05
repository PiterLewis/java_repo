package utad.dso.tema3;

public class TextStrategyPattern {
	public static void main(String[] args) {
		TextFormatter formatter = new CapTextFormatter();
		TextEditor editor = new TextEditor(formatter);
		editor.format("Testing text in caps");
		
		formatter = new LowerTextFormatter();
		editor = new TextEditor(formatter);
		editor.format("Testing text in lower");
		
		formatter = new CamelCaseFormatterStrategy();
		editor = new TextEditor(formatter);
		editor.format("hOlaaaa");
		
		editor = new TextEditor();
		editor.format("Te devuelvo la misma cadena");
	}
}
