package com.utad.poo.practica;
//A)
public class EJEMPLO {
	// B)declara el metodo main
	public static void main(String[] args) {
		
		//c , d y e
		String shortMsg = "ShortMessage";
		String longMsg = "Looooooooooooong message";
		boolean printShort = true;
		//f
		//int counter;
		
		//System.out.printf("Valor inicial de counter : &d\n", counter);
		//"the local variable counter may not have been initialized", un error
		//de compilacion por no haber inicializado "counter"
		
		
		// g
		if( printShort ) {
			// concatené un salto de línea con el tipo primitivo para organizar mejor la
			//salida por terminal
			System.out.print(shortMsg + "\n");
		//h
		}else if (!printShort) {
			System.out.print(longMsg);
		}
		
		//i
		System.out.print("this message is always printed\n");
		
		//j
		
		for(int i = 0; i <= 10; i++) {
			System.out.print("Are we there yet?\n");
		}
		
		//k
		int j = 0;
		while( j <= 7) {
			System.out.print("im going to pass this course\n");
			j++;
		}
		
		
	}
	
}
