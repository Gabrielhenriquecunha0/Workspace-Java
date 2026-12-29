package listaF;

import java.util.Scanner;

public class F3 {

	public static void main(String[] args) {
		Scanner  leia = new Scanner(System.in);
		double n1, n2, n3, n4, media;
		System.out.println("Digite a 1° nota do aluno ");
		n1 = leia.nextInt();
		System.out.println("Digite a 2° nota do aluno ");
		n2 = leia.nextInt();
		System.out.println("Digite a 3° nota do aluno ");
		n3 = leia.nextInt();
		System.out.println("Digite a 4° nota do aluno ");
		n4 = leia.nextInt();
		 
		media = ((n1 + n2 + n3 + n4) / 4);
		System.out.println("Média:" + media);
		 
		if (media >= 5) {
			System.out.println("Parabéns você foi aprovado ");
		}else {
			System.out.println("Reprovado!!! ");
		}



	}

}
