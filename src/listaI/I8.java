package listaI;

import java.util.Scanner;

public class I8 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, func, cod;
		double sal, salN, reaj; 
		System.out.println("Quanto funcionarios irão ter reajuste: ");
		func = leia.nextInt();
		
		for(i = 1; i <= func; i++) {
			System.out.println("Digite o salário do " + i + "° funcionario: ");
			sal = leia.nextDouble();
			System.out.println("Digite o código do funcionário: ");
			cod = leia.nextInt();
			
			switch(cod) {
			case 1:
				reaj = sal * 0.05;
				salN = sal + reaj;
				System.out.println("Salario antigo: " + sal);
				System.out.println("Reajuste: " + reaj);
				System.out.println("Salario novo: " + salN);
				break;
			case 2:
				reaj = sal * 0.15;
				salN = sal + reaj;
				System.out.println("Salario antigo: " + sal);
				System.out.println("Reajuste: " + reaj);
				System.out.println("Salario novo: " + salN);
				break;
			case 3:
				reaj = sal * 0.25;
				salN = sal + reaj;
				System.out.println("Salario antigo: " + sal);
				System.out.println("Reajuste: " + reaj);
				System.out.println("Salario novo: " + salN);
				break;
			case 4:
				reaj = sal * 0.30;
				salN = sal + reaj;
				System.out.println("Salario antigo: " + sal);
				System.out.println("Reajuste: " + reaj);
				System.out.println("Salario novo: " + salN);
				break;
			default:
				System.out.println("Codigo inválido!!!");
			}
			
			
			
		}
		
		
		
	}

}
