package practica4;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Lampara implements Comparable <Lampara> {
	public static final Integer MAX_LAMPARAS = 5;
	
	private static Integer numLamparas; 
	private Integer idLampara; 			
	
	static { 
		Lampara.numLamparas = 0;
	}
	
	public Lampara () {
		this(Lampara.numLamparas);
	}
	
	public Lampara (Integer idLampara) {
		this.idLampara = idLampara;
		Lampara.numLamparas++;
	}
	
	public String toString() {
		return "Lampara [ID=" + idLampara + "]";
	}
	
	public int compareTo (Lampara otraLampara) {
		int comparacion = 0;
		
		if (this.idLampara > otraLampara.idLampara) {
			comparacion=1;
		}else if(this.idLampara < otraLampara.idLampara) {
			comparacion=-1;
		}
		
		return comparacion;
	}
	
	public boolean equals (Object otroObjeto) {
		boolean igual = false;
		
		if(otroObjeto instanceof Lampara) {
			Lampara otraLampara = (Lampara) otroObjeto;
			igual = this.idLampara.equals(otraLampara.idLampara);
		}
		
		return igual;
	}
	
	public static int buscaLamparas(Lampara lamparaBuscar,List<Lampara> lamparas) {
		int posicion = -1;
		int i=0;
		
		do {
			if(lamparaBuscar.equals(lamparas.get(i))) {
				posicion = i;
			}
			
			i++;
		}while(i<Lampara.MAX_LAMPARAS && posicion==-1);
		
		return posicion;
	}
	
	public static void main(String[] args) {
		List<Lampara> lamparas = new ArrayList<Lampara>();
		int posicionBusqueda=0;
		
		for (int i=Lampara.MAX_LAMPARAS; i>0; i--) {
			Lampara lampara = new Lampara(i);
			System.out.println(lampara);
			lamparas.add(lampara);
		}
		
		System.out.println("Número de lamparas: " + Lampara.numLamparas);
		System.out.println(lamparas);
		
		Collections.sort(lamparas);
		System.out.println(lamparas);
		
		Lampara otraLampara = new Lampara(2);
		
		System.out.println("otraLampara es igual a la primera de la lista");
		System.out.println(otraLampara.equals(lamparas.getFirst()));
		
		posicionBusqueda = buscaLamparas(otraLampara,lamparas);
		
		if(posicionBusqueda!=-1) {
			System.out.println(lamparas.get(posicionBusqueda));
		}else {
			System.out.println("No se ha encontrado la lampara");
		}
	}
	

}