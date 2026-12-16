package c3ejercicioB;
import java.util.Scanner;
public class C3ejercicioB {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		int num1;
		int num2;
		int num3;
		
		System.out.print("Introduzca su primer número: ");
		num1=s.nextInt();
		System.out.print("Introduzca su segundo número: ");
		num2=s.nextInt();
		System.out.print("Introduzca su tercer número: ");
		num3=s.nextInt();
		
		if (num1>num2) {
			if (num1>num3) {
				System.out.println("El primer número es el mayor.");
			}
		} else if (num2>num1) {
				if (num2>num3) {
					System.out.println("El segundo número es el mayor.");
				}
				else if (num3>num1) {
					if (num3>num2) {
						System.out.println("El tercer número es el mayor.");
					}
				}
			} else { System.out.println("Tus números son inválidos.");
			System.out.println("hola todos");

			}
		}
	}
