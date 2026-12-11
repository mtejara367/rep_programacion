package boletin1.ejercicios.com;
import java.util.Scanner;
public class ejercicio1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Dime el primer numero");
		int num1 = Integer.valueOf(sc.nextLine());
		System.out.print("Dime el segundo numero");
		int num2 = Integer.valueOf(sc.nextLine());
		for (int i=num1; i<num2; i++) {
		System.out.println(i);
		}
		sc.close();
	}
}