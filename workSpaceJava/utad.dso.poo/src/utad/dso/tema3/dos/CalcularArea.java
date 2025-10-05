package utad.dso.tema3.dos;
import java.util.*;
public class CalcularArea {
	public static void main(String[] args) {
		Double parametro = 3.5; 
		
		System.out.println("Elige 1 o 2");
		Scanner scanRRRRR = new Scanner(System.in);
		Integer n = scanRRRRR.nextInt();
		 
		//uno para el area del circulo
		if(n == 1) {
			AreaStrategy strat = new CircleAreaStrategy();
			ContextAreaStrategy calculo = new ContextAreaStrategy(strat);
			double res = calculo.calcularArea(parametro);
			System.out.println(res);
		}else {
			AreaStrategy strat = new SquareAreaStrategy();
			ContextAreaStrategy calculo = new ContextAreaStrategy(strat);
			double res = calculo.calcularArea(parametro);
			System.out.println(res);
		}
	}
}
