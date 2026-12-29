package listaG;

import java.util.Scanner;

public class G3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double salA, reaj, salN;
		int cod;
		System.out.println("Digite o seu codigo:");
		cod = leia.nextInt();
		System.out.println("Digite o Salário atual");
		salA = leia.nextDouble();
		
		
		switch(cod) {
		case 5:
			reaj = salA * 0.05;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 15:
			reaj = salA * 0.10;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 20:
			reaj = salA * 0.15;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 25:
			reaj = salA * 0.20;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 30:
			reaj = salA * 0.25;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		case 35:
			reaj = salA * 0.30;
			salN = salA + reaj;
			System.out.println("Salário Antigo: " + salA);
			System.out.println("Reajuste: " + reaj);
			System.out.println("Salário novo: " + salN);
			break;
		default:
			System.out.println("Código Inválido!!!");
		}
		
	}

}
