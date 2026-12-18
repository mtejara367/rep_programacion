package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserte un número");
		int numero = sc.nextInt();
		int cantidad =0;
		int mayor =numero;
		int menor = numero;
		while (cantidad <10) {
			System.out.println("Inserte un número");
			numero = sc.nextInt();
			if (numero > mayor) {
				mayor = numero;
				
			}
			if (numero < menor) {
				menor = numero;
			}
			cantidad = cantidad+1;
		}
		System.out.println(mayor);
		System.out.println(menor);
		sc.close();
	}

}
