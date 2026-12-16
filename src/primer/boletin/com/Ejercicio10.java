package primer.boletin.com;
import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double salarioBase;
		do {
			System.out.println("Inserta un salario (entre 900 y 5000): ");
			salarioBase = sc.nextDouble();
		} while (salarioBase < 900 || salarioBase > 5000);

		System.out.println("Inserta años de antigüedad: ");
		int antiguedad = sc.nextInt();
		System.out.println("Inserta número de horas extras: ");
		int horasExtras = sc.nextInt();

		double bonus = 0;
		if (antiguedad >= 5) {                      
			double porcentaje = antiguedad * 2; 
			bonus = salarioBase * porcentaje / 100;
		}

		double pagoHorasExtras = 15 * horasExtras;
		double salarioTotal = salarioBase + bonus + pagoHorasExtras;

		System.out.println("Salario total: " + salarioTotal + " €");
		sc.close();
	}
}
