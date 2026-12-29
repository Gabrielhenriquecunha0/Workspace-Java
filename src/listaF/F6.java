package listaF;

import java.util.Scanner;

public class F6 {

	public static void main(String[] args) {
			Scanner leia = new Scanner(System.in);
			double salA, cod, salN, reaj;
			
			System.out.println("Digite o salário do funcionário ");
			salA = leia.nextDouble();
			System.out.println("Digite o código do funcionário ");
			cod = leia.nextDouble();
			
			if(cod == 1) {
				System.out.println("Função: Operador");
				reaj = (salA * 0.05);
				salN = (salA + reaj);
				System.out.println("Salário antigo:" + salA);
				System.out.println("Reajuste:" + reaj);
				System.out.println("Salário novo:" + salN);
			}else if(cod == 2) {
				System.out.println("Função: Programador");
				reaj = (salA * 0.10);
				salN = (salA + reaj);
				System.out.println("Salário antigo:" + salA);
				System.out.println("Reajuste:" + reaj);
				System.out.println("Salário novo:" + salN);
			}else if(cod == 3) {
				System.out.println("Função: Analista");
				reaj = (salA * 0.15);
				salN = (salA + reaj);
				System.out.println("Salário antigo:" + salA);
				System.out.println("Reajuste:" + reaj);
				System.out.println("Salário novo:" + salN);
			}else if(cod == 4) {
				System.out.println("Função: Gerente");
				reaj = (salA * 0.20);
				salN = (salA + reaj);
				System.out.println("Salário antigo:" + salA);
				System.out.println("Reajuste:" + reaj);
				System.out.println("Salário novo:" + salN);
			}else {
				System.out.println("Código invalido!");
			}
				
	}

}
