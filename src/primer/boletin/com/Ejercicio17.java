package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("¿Cuántos numeros deseas introducir?");
		int cantidad = sc.nextInt();
		System.out.println("Introduce un numero");
		int num = sc.nextInt();
		int suma =0;
		int producto = 1;
		for (int i = 0; i<=cantidad; i++){
			System.out.println("Introduce otro numero");
			num = sc.nextInt();
			suma = suma +num;
			producto = producto * num;
		
			while(num<0) {
				System.out.println("Introduce un numero positivo, por favor");
				num = sc.nextInt();
			}
			
		}
		int media = suma / cantidad;
		System.out.println(media);
		System.out.println(suma);
		System.out.println(producto);
		sc.close();
	}

}