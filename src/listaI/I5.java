package listaI;

import java.util.Scanner;

public class I5 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double i, a, nota, media;
		String nome;
		for(a = 1; a < 11; a++) {
			nota = 0;
			media = 0;
			System.out.println("Digite o nome do " + a + "° aluno");
			nome = leia.next();
			for(i = 0; i <= 3; i++) {
				System.out.println("Digite a " + (i + 1) + "° nota do aluno: ");
				nota = leia.nextDouble();
				media += nota;
			}
			media = media / 4;
			System.out.println("Nome aluno: " + nome);
			System.out.println("Media do aluno: " + media + "\n");
		}
	}

}
