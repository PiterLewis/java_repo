package utad.dso.poo.tema3.tres;
import java.util.*;
import utad.dso.tema3.dos.AreaStrategy;
import java.util.ArrayList;
import java.util.List;

public class InyectionContextAreaStrategy extends ContextAreaStrategy {
	
	private List<GeometricArea> geometricAreaList;
	
	public InyectionContextAreaStrategy() {
		this(new ArrayList<GeometricArea>());
	}
	public InyectionContextAreaStrategy(List<GeometricArea> geometricAreaList) {
		this(new CircleAreaStrategy(), geometricAreaList);
	}
	public InyectionContextAreaStrategy(AreaStrategy areaStrategy, List<GeometricArea> geometricAreaList) {
		super(areaStrategy);
		this.geometricAreaList = geometricAreaList;
	}
	
	public List<GeometricArea> getGeometricAreaList(){
		return this.geometricAreaList;
	}
	public void setGeometricAreaList(List<GeometricArea> geometricAreaList) {
		this.geometricAreaList = geometricAreaList;
		
	}
	
	public void sort(Comparator <GeometricArea> comparator) {
		this.geometricAreaList.sort(comparator);
	}
	
	public void print() {
		for(GeometricArea geometricArea : geometricAreaList) {
			System.out.println(geometricArea);
		}
		
	}
	
	public static double getRandomDoubleBetweenRange(double min, double max) {
		return (Math.random()*(max-min) + min);
	}
}
