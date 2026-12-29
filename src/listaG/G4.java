package listaG;

import java.util.Scanner;

public class G4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int cod;
		double salA, reaj, salN;
		System.out.println("Digite o seu codigo:");
		cod = leia.nextInt();
		System.out.println("Digite o Salário atual");
		salA = leia.nextDouble();
		
		
		switch(cod) {
		case 1:
			reaj = salA * 0.05;
			salN = salA + reaj;
			System.out.println("Função: Operador");
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 2:
			reaj = salA * 0.10;
			salN = salA + reaj;
			System.out.println("Função: Programador");
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 3:
			reaj = salA * 0.15;
			salN = salA + reaj;
			System.out.println("Função: Analista");
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 4:
			reaj = salA * 0.25;
			salN = salA + reaj;
			System.out.println("Função: Gerente");
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		default:
			System.out.println("Código Inválido!!!");
		}
		
		
	}

}
