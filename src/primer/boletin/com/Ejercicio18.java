package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("¿Cuantos terminos de Fibonacci quieres?");
		int terms = sc.nextInt();
		int pos1 = 0;
		int pos2 = 1;
		int res = 1;
		for (int i=1;i<=terms; i++) {
			res = pos1 + pos2;
			pos1 = pos2;
			pos2 = res;
			res = 0;
			System.out.println(pos1 + pos2 + res);
		}
		sc.close();
	}

}
