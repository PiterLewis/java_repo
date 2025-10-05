package utad.dso.tema3;
//String builder
public class CamelCaseFormatterStrategy implements TextFormatter{
	
	//estrategia 5
	public void format(String text) {
		StringBuilder formatear = new StringBuilder();
		for(int i = 0; i< text.length(); i++) {
			char caracter = text.charAt(i);
			if(i % 2 == 0) {
				formatear.append(Character.toUpperCase(caracter));
			}else {
				formatear.append(Character.toLowerCase(caracter));
			}
		}
		System.out.println(formatear);
		
		/*
		public void format(String text) {
		    String formattedText = "";
		    for (int i = 0; i < text.length(); i++) {
		        String currentChar = text.substring(i, i + 1); // Obtiene el carácter actual como substring
		        if (i % 2 == 0) {
		            formattedText += currentChar.toUpperCase(); // Convierte a mayúscula
		        } else {
		            formattedText += currentChar.toLowerCase(); // Convierte a minúscula
		        }
		    }
		    System.out.println(formattedText);
		  }		  
		 */
	}
	
   
}
