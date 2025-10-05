package casoDeUsoPatronDecorator;
import java.util.*;

public class KinderGarden {
	
	private final List<RewardComponent> babies;
	
	public KinderGarden() {
		this.babies = new ArrayList<RewardComponent>();
	}
	
	public List<RewardComponent> getBabies() {
		return babies;
	}

	public void checkBabies() {
		System.out.println("============Pasamos lista ===========");
		for(RewardComponent baby: babies) {
			System.out.println(baby.getDescription());
		}
	}
}
