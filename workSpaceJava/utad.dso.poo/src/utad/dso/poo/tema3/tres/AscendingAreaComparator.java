package utad.dso.poo.tema3.tres;

import java.util.Comparator;
public class AscendingAreaComparator implements Comparator<GeometricArea>{
	public int compare(GeometricArea o1, GeometricArea o2) {
		return o1.getArea().compareTo(o2.getArea());
	}
	

}
