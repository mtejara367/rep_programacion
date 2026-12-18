package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio16 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un numero");
		int numero = sc.nextInt();
		int contador = 0;
		int c_impares = 0;
		int t_impares = 0;
		int mayor_pares = 0;
		while (numero >= 0) {
			contador = contador + 1;
			if (numero % 2 != 0) {
				c_impares = c_impares + 1;
				t_impares = t_impares + numero;
			}
			if (numero % 2 == 0 && numero > mayor_pares) {
				mayor_pares = numero;
			}
			System.out.println("Introduce otro numero");
			numero = sc.nextInt();
		}

		System.out.println("Total numeros introducidos: " + contador);
		if (c_impares > 0) {
			double media = (double) t_impares / c_impares;
			System.out.println("Media de impares: " + media);
		} else {
			System.out.println("No se han introducido numeros impares");
		}
		System.out.println("Mayor de los pares: " + mayor_pares);
		sc.close();
	}

}
