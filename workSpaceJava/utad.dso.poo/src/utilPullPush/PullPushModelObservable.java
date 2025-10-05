package utilPullPush;
import java.util.*;
public class PullPushModelObservable extends PullModelObservable{
	
	public void setWeatherState(String weatherState) {
		super.weatherState = state;
		setChanged();
		notifiObservers("Last new" + this.weatherState); // introduzco un parametro.
	}
}
