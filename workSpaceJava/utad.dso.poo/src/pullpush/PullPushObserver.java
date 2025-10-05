package pullpush;
/**
 * Interface de un observador que aplica protocolo Pull-Push 
 *
 * @author  Miguel Ángel Mesas Uzal
 * fecha:   2022-2023
 *
 */
public interface PullPushObserver {
	void update(PullPushSubject subject, Object object);
}
