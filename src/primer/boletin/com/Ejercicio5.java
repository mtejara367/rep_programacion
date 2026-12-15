package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Inserte el primer valor: ");
		int num_1 = sc.nextInt();
		System.out.println("Inserte el segundo valor: ");
		int num_2 = sc.nextInt();
		int total = 0;
		for (int i=0; i<num_2; i++ ) {
			total = total + num_1;
		}
		System.out.println(total);
		sc.close();
	}
}
