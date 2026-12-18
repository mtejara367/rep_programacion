package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserte el numero: ");
		int num = sc.nextInt();
		int sum = 0;
		for ( int i=1; i<num;i++ ) {
			if(num%i==0){
				sum = sum + i;
			}
		}
		if (sum == num){
			System.out.println("Es perfecto");
		}
		sc.close();
	}

}