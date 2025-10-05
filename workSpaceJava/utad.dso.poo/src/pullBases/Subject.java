package pullBases;

//Interfaz para aniadir, quitar y notificar observers
public interface Subject {
	void attach(Observer observer);
	void dettach(Observer observer);
	void notifyObservers();
}
