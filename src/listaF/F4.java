package listaF;

import java.util.Scanner;

public class F4 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double nota1, nota2, nota3, nota4, notaE, media;
		
		System.out.println("Digite a 1° nota:");
		nota1 = leia.nextDouble();
		System.out.println("Digite a 2° nota:");
		nota2 = leia.nextDouble();
		System.out.println("Digite a 3° nota:");
		nota3 = leia.nextDouble();
		System.out.println("Digite a 4° nota:");
		nota4 = leia.nextDouble();
		
		media = ((nota1 + nota2 + nota3 + nota4) / 4);
		
		if(media >= 7) {
			System.out.println("Aprovado, parabéns!!!");
		}else if(media < 7) {
			System.out.println("Digite a nota de Exame do aluno!");
			notaE = leia.nextDouble();
			media = ((nota1 + nota2 + nota3 + nota4 + notaE) / 5);
			if (media >= 5) {
				System.out.println("Aprovado por Exame!!! Mais cuidado na próxima.");
			}else {
			System.out.println("Reprovado!!!!!");
			}
		}
	}

}
