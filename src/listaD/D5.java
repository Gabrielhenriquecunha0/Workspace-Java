package listaD;

import java.util.Scanner;

public class D5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double a, b, c;
		System.out.println("Digite o valor de A:");
		a = leia.nextDouble();
		System.out.println("Digite o valor de B:");
		b = leia.nextDouble();
		System.out.println("Digite o valor de C:");
		c = leia.nextDouble();
		
		
		if(a < b) {
			if(b < c) {
				System.out.println(a);
				System.out.println(b);
				System.out.println(c);
			}
		}
		if(b < a) {
			if(a < c) {
				System.out.println(b);
				System.out.println(a);
				System.out.println(c);
			}
		}
		if(b < c) {
			if(c < a) {
				System.out.println(b);
				System.out.println(c);
				System.out.println(a);
			}
		}
		if(c < a) {
			if(a < b) {
				System.out.println(c);
				System.out.println(a);
				System.out.println(b);
			}
		}
		if(c < b) {
			if(b < a) {
				System.out.println(c);
				System.out.println(b);
				System.out.println(a);
			}
		}
		if(a < c) {
			if(c < b) {
				System.out.println(a);
				System.out.println(c);
				System.out.println(b);
			}
		}
	}

}
