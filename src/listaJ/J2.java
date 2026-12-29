package listaJ;

import java.util.Scanner;

public class J2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, num;
		i = 1;
		System.out.println("Escreva algum numero inteiro:");
		num = leia.nextInt();
		
		while (i <= num) {
			if(i % 2 == 0) {
				System.out.println(i +" Numero par");
			}else {
				System.out.println(i + " Numero impar");
			}
			i++;
		}
				
	}

}
