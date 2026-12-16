package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio11 {

	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserte un número base: ");
		int base = sc.nextInt();
		System.out.println("Inserte numero suma límite: ");
		int limite = sc.nextInt();
		int num = base;
		for (int i=base;i<=base+limite; i++) {
			num = num + i;
			System.out.println(num);
		}
		sc.close();
	}

}
