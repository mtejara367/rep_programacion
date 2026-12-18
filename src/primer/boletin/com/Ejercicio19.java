package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio19 {

	public static double calcularAreaCirculo(int radio) {
		double resultado = Math.PI*radio*radio;
		return resultado;
	}
	public static double calcularVolumenCirculo(int radio){
		double resultado = (4.0/3)*Math.PI*radio*radio*radio;
		return resultado;
	}
	public static double calcularLongitudCirculo(int radio){
		double resultado = 2*Math.PI*radio;
		return resultado;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserte el radio de la circunferencia");
		int radio = sc.nextInt();
		
		System.out.println("Inserte area, longitud o volumen");
		String opcion = sc.next();
		
		if (opcion.equals("area")) {
			double salida = calcularAreaCirculo(radio);
			System.out.println(salida);
		} else if (opcion.equals("volumen")) {
			double salida = calcularVolumenCirculo(radio);
			System.out.println(salida);
			
		} else if (opcion.equals("longitud")) {
			double salida = calcularLongitudCirculo(radio);
			System.out.println(salida);
		}
		sc.close();
	}
	
}