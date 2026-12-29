package listaI;

import java.util.Scanner;

public class I7 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, alunos, idade, media;
		idade = 0;
		System.out.println("Quantos alunos existem na sala: ");
		alunos = leia.nextInt();
		
		for(i = 1; i <= alunos; i++) {
			System.out.println("Qual a idade do " + i + "° aluno");
			idade += leia.nextInt();
		}
		media = idade / alunos;
		System.out.println("Numero de alunos na sala: " + alunos);
		System.out.println("Idade média da sala: " + media);
	}

}
