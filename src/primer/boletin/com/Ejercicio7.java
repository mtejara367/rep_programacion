package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserte el primer número");
		int num_1 = sc.nextInt();
		System.out.println("Inserta el segundo número");
		int num_2 = sc.nextInt();
		if (num_1%num_2 == 0) {
			System.out.println("El numero "  + num_1 + " es multiplo de " + num_2);
		} else if (num_2%num_1 == 0)
			System.out.println("El numero "  + num_2 + " es multiplo de " + num_2);
		sc.close();
	}

}
