package listaF;

import java.util.Scanner;

public class F5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double cod, salN, salA, reaj;
		System.out.println("Digite o Sálario antigo do funcionário ");
		salA = leia.nextDouble();
		System.out.println("Digite o código do funcionário ");
		cod = leia.nextDouble();
		
		if(cod == 1) {
			reaj = (salA * 0.05);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else if(cod == 2) {
			reaj = (salA * 0.10);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else if(cod == 3) {
			reaj = (salA * 0.15);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else if(cod == 4) {
			reaj = (salA * 0.20);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else if(cod == 5) {
			reaj = (salA * 0.25);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else if(cod == 6) {
			reaj = (salA * 0.30);
			salN = (salA + reaj);
			System.out.println("Salário antigo:" + salA);
			System.out.println("Reajuste:" + reaj);
			System.out.println("Salário novo:" + salN);
		}else {
			System.out.println("Código inválido!!!");
		}
		
	}

}
