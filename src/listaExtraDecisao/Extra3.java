package listaExtraDecisao;

import java.util.Scanner;

public class Extra3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double horasT, valorH, salario, horasM, valorE, horasE;
		
		System.out.println("Digite as horas trabalhadas na semana deste funcionário: ");
		horasT = leia.nextDouble();
		System.out.println("Digite o valor da hora trabalhada: ");
		valorH = leia.nextDouble();
		
		salario = (horasT * valorH) * 5;
		horasM = horasT * 5;
		
		if(horasT > 40) {
			horasE = horasT - 40;
			valorE = valorH + valorH * 0.50;
			salario += horasE * valorE;
		}
		
		System.out.println("Horas trabalhadas na semana: " + horasT);
		System.out.println("Horas trabalhadas no mês: " + horasM);
		System.out.println("Salario final: " + salario);
		
	}

}
