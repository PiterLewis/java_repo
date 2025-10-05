package utad.dso.patronObserver;

public interface Observer {	
	//Metodo para actualizar temperatura 
	/*PARA EL PULL
	void actualizar(); Sin argumento. Le dices -> he hecho un cambio 
	 */
	void actualizar(double temperatura);
	
}
