package practica2;
public class Ejercicio3 {
	public static void main(String[] args) {
        
        int[] miArray = {1, 2, 3, 4, 5};

        
        int[] arrayClonado = clonarArray(miArray);

      
        System.out.print("Array original: ");
        for (int num : miArray) {
            System.out.print(num + " ");
        }

       
        System.out.print("\nArray clonado: ");
        for (int num : arrayClonado) {
            System.out.print(num + " ");
        }
		}
	 
	public static int[] clonarArray(int[] arrayOriginal) {
	        
	        int[] arrayClonado = new int[arrayOriginal.length];

	        
	        for (int i = 0; i < arrayOriginal.length; i++) {
	            arrayClonado[i] = arrayOriginal[i];
	        }

	        
	        return arrayClonado;
	    }
}