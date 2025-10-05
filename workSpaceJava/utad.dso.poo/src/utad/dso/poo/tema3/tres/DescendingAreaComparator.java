package utad.dso.poo.tema3.tres;
import java.util.Comparator;
public class DescendingAreaComparator implements Comparator<GeometricArea>{

	public int compare(GeometricArea o1, GeometricArea o2) {
		return o2.getArea().compareTo(o1.getArea());
	}
}


