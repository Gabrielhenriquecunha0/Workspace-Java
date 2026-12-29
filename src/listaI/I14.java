package listaI;

import java.util.Scanner;

public class I14 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, num, num1;
		num1 = 0;
		
		System.out.println("Digite o numero que você deseja ver o fatorial: ");
		num = leia.nextInt();
		num1 = num - 1;
		
		for(i = 1; i <= num; i++) {
			if(num1 != 0) {
				num = num * num1;
				num1--;
			}
		}
		
		System.out.println("Fatorial: " + num);
	}

}
