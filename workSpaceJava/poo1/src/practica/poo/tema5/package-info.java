package practica.poo.tema5;


public class UsingSimpleException {
	public void method() throws SimpleException{
		System.out.println("Throw SimpleException from method()");
		throw new SimpleException();
	}
	public static void main(String[] args) {
		UsingSimpleException use = new UsingSimpleException();
		try {
			use.method();
		} catch (SimpleException e) {
			System.out.println("Capturado error!");
		}
	}
}