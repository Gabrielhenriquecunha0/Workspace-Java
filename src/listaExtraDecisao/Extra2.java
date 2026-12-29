package listaExtraDecisao;

import java.util.Scanner;

public class Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double nota1B1, nota2B1, nota1B2, nota2B2, nota1B3, nota2B3, nota1B4, nota2B4;
		double mediaB1, mediaB2, mediaB3, mediaB4, notaC, mediaF;
		
		//Primeiro Bimestre
		System.out.println("Digite a 1° nota do Primeiro Bimestre:");
		nota1B1 = leia.nextDouble();
		System.out.println("Digite a 2° nota do Pimeiro Bimestre:");
		nota2B1 = leia.nextDouble();
		
		mediaB1 = (nota1B1 + nota2B1) / 2;
		
		//Segundo Bimestre
		System.out.println("Digite a 1° nota do Segundo Bimestre:");
		nota1B2 = leia.nextDouble();
		System.out.println("Digite a 2° nota do Segundo Bimestre:");
		nota2B2 = leia.nextDouble();
		
		mediaB2 = (nota1B2 + nota2B2) / 2;
		
		//Terceiro Bimestre
		System.out.println("Digite a 1° nota do Terceira Bimestre:");
		nota1B3 = leia.nextDouble();
		System.out.println("Digite a 2° nota do Terceira Bimestre:");
		nota2B3 = leia.nextDouble();
		
		mediaB3 = (nota1B3 + nota2B3) / 2;

		//Quarto Bimestre
		System.out.println("Digite a 1° nota do Quarto Bimestre:");
		nota1B4 = leia.nextDouble();
		System.out.println("Digite a 2° nota do Quarto Bimestre:");
		nota2B4 = leia.nextDouble();
		
		mediaB4 = (nota1B4 + nota2B4) / 2;
		
		mediaF = (mediaB1 + mediaB2 + mediaB3 + mediaB4) / 4;
		
		System.out.println("Digite a nota de corte: ");
		notaC = leia.nextDouble();
		
		System.out.println("Media do aluno Primeiro Bimestre: " + mediaB1);
		System.out.println("Media do aluno Segundo Bimestre: " + mediaB2);
		System.out.println("Media do aluno Terceiro Bimestre: " + mediaB3);
		System.out.println("Media do aluno Quarto Bimestre: " + mediaB4 + "\n");
		System.out.println("Media final do aluno: " + mediaF);
		
		if(mediaF >=  notaC) {
			System.out.println("Aluno APROVADO!!!");
		}else {
			System.out.println("Aluno REPROVADO!!!!");
		}
		
	}

}
