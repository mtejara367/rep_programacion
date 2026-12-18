package primer.boletin.com;
import java.util.Scanner;
public class Ejercicio9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
				char c = sc.next().charAt(0);
	    if (c == '(' || c == ')' || c == '{' || c == '}') {
	        System.out.println("paréntesis o llaves"); 
	    } else if (Character.isUpperCase(c)) {
	        System.out.println("letra mayúscula"); 
	    } else if (Character.isLowerCase(c)) {
	        System.out.println("letra minúscula"); 
	    } else if (c >= '0' && c <= '9') {
	        System.out.println("dígito entre 0 y 9"); 
	    } else if (c == ',' || c == '.' || c == ';' || c == ':' || c == '!' || c == '?') {
	        System.out.println("signo de puntuación"); 
	    } else if (Character.isWhitespace(c)) {
	        System.out.println("espacio en blanco"); 
	    } else {
	        System.out.println("otro carácter"); 
	    }
	    sc.close();
	}
}