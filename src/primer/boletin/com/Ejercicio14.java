package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = 0;
		while (num1 >=0) {
			System.out.println("Inserte numero: ");
			num1 = sc.nextInt();
			int cuadrado = num1 * num1;
			System.out.println("En cuadrado de " + num1 + " es " + cuadrado);
			
		}
		sc.close();
	}
	
}
