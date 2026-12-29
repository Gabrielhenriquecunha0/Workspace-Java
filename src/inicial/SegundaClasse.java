package inicial;

import java.util.Scanner;

public class SegundaClasse {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int num1, num2, res;
		
		System.out.println("Digite o 1° número");
		num1 = leia.nextInt();
		System.out.println("Digite o 2° número");
		num2 = leia.nextInt();
		
		res = (num1 + num2);
		
		System.out.println("A soma dos números é " + res + ".");
	
	}

}
