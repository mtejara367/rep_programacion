package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println ("Inserta el primer numero");
		int n1 = sc.nextInt();
		System.out.println("Inserta el segundo número");
		int n2 = sc.nextInt();
		int contador = 1;
		while (contador < 11) {
			n1 = n1+1;
			if (n1%n2 == 0){
				System.out.println(n1);
				contador = contador +1;
			}
		}
		sc.close();
	}
}
