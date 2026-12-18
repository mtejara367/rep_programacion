package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce el primer número");
		int num_1 = sc.nextInt();
		System.out.println("Introduce el segundo número");
		int num_2 = sc.nextInt();

		int mayor;
		if (num_1 > num_2) {
			mayor = num_1;
		} else {
			mayor = num_2;
		}

		boolean primosEntreSi = true;
		for (int i = 2; i <= mayor; i++) {
			if (num_1 % i == 0 && num_2 % i == 0) {
				primosEntreSi = false;
			}
		}

		if (primosEntreSi) {
			System.out.println("Los números " + num_1 + " y " + num_2 + " son primos entre sí");
		} else {
			System.out.println("Los números " + num_1 + " y " + num_2 + " no son primos entre sí");
		}

		sc.close();
	}

}