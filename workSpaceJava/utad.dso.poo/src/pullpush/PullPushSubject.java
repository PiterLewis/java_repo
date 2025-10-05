package pullpush;
/**
 * Interface de un modelo observable que aplica protocolo Pull-Push 
 *
 * @author  Miguel Ángel Mesas Uzal
 * fecha:   2022-2023
 *
 */
public interface PullPushSubject {
	void attach(PullPushObserver observer);
	void detach(PullPushObserver observer);
	void notifyObservers();
}
