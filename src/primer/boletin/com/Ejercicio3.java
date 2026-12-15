package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int mayor = 0;
		System.out.println("Inserta un número: ");
		int num = sc.nextInt();
		mayor = 0;
		while (num >= 100) {
			System.out.println("Inserta otro numero: ");
			num = sc.nextInt();	
			if (num > mayor) {
				mayor = num;
			}
		}
		sc.close();
		System.out.println(mayor);
	}
}