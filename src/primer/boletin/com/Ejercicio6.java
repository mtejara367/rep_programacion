package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduzca un número");
		int num = sc.nextInt();
		System.out.println("Introduzca el número módulo");
		int mod = sc.nextInt();
		do {
			num = num - mod;
		} while (num >= mod);
		System.out.println(num);
		sc.close();
	}
}
