package listaF;

import java.util.Scanner;

public class F7 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double x, y, z;
		System.out.println("Digite o valor de x:");
		x = leia.nextDouble();
		System.out.println("Digite o valor de y:");
		y = leia.nextDouble();
		System.out.println("Digite o valor de z:");
		z = leia.nextDouble();
		
		if(x + y < z) {
			System.out.println("Isso não é um triangulo!");
		}else if(z + x < y) {
			System.out.println("Isso não é um triangulo!");
		}else if(y + z < x) {
			System.out.println("Isso não é um triangulo!");
		}else {
			System.out.println("Isso é um triangulo!");
			if(x == y) {
				System.out.println("Um Triangulo Isóceles.");
				if(y == z) {
					System.out.println("Um triangulo Equilátero.");
				}
			}else if(y == z) {
				System.out.println("Um Triangulo Isóceles.");
			}else if(x == z) {
				System.out.println("Um Triangulo Isóceles.");
			}
			if(x != y) {
				if(y != z) {
					if(x != z) {
						System.out.println("Um triangulo Escaleno.");
					}
				}
			}
				
		}
		
	}

}
