package listaD;

import java.util.Scanner;

public class D9 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double cod, salA, salN, reaj;
		System.out.println("Digite o seu salário: ");
		salA = leia.nextDouble();
		System.out.println("Digite o seu código: ");
		cod = leia.nextDouble();
		
		if(cod < 1) {
			System.out.println("Codigo inválido!!!");
		}	
		if(cod > 3) {
			System.out.println("Codigo inválido!!!");
		}
		if(cod == 1) {
			reaj = salA * 0.05;
			salN = salA + reaj;
			System.out.println("Função Operador");
			System.out.println("Salário Antigo " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário Novo: " + salN);
		}
		if(cod == 2) {
			reaj = salA * 0.10;
			salN = salA + reaj;
			System.out.println("Função Programador");
			System.out.println("Salário Antigo " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário Novo: " + salN);
		
		}	
		if(cod == 3) {
			reaj = salA * 0.15;
			salN = salA + reaj;
			System.out.println("Função Analista");
			System.out.println("Salário Antigo " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário Novo: " + salN);
		}	
		
	}

}
