package dso.weatherState;
import java.util.*;

public interface PullPushObserver {
	void aniadirObservador(Observable observable);
	void quitarObservador(Observable observable);
	void update(Observable o, Object arg); // más completo
}
