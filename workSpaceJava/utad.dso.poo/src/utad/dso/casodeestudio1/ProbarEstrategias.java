package utad.dso.casodeestudio1;

public class ProbarEstrategias {
	public static void main(String[] args) {
	    Guarderia jornada = new Guarderia();
	    
	    /* Empezamos el mes en el día 1 y terminamos en el 31 */
	    for (int contadorLocal = 1; contadorLocal <= 31; contadorLocal++) {
	    	
	    	if (contadorLocal == 15) {
	    		/* Establecemos la jornada de wong */
	            jornada.setPasar(new DoctorWangEstrategia());
	            
	            } else if (contadorLocal == 28) {
	            /* Establecer estrategia Fong */
	            jornada.setPasar(new DoctorFongEstrategia());
	            
		        }else {
		        /* Establecemos estrategia por defecto */  
		        	jornada.setPasar(new NoHayDoctor());
		        }
	    	
	    	/* Pequeña descripción para ayudarnos */
	    	System.out.println("Jornada : " + contadorLocal);
	    	/* Printeamos los métodos */
	    	jornada.analisisGeneral();
	    }
	}

}
