package listaI;

import java.util.Scanner;

public class I11 {
	
	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, num;
		num = 0;
		for(i = 1; i <= 100; i++) {
			num += i;
		}
		
		System.out.println("A soma dos 100 primeiro numeros: " + num);
		
		
	}

}
