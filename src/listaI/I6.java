package listaI;

import java.util.Scanner;

public class I6 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double nota, media, apro;
		String nome;
		nota = 0;
		media = 0;
		apro = 0;
		for(int a = 1; a <= 20; a++) {
			System.out.println("Digite o nome do " + a + "° aluno");
			nome = leia.next();
			for(int i = 0; i <= 3; i++) {
				System.out.println("Digite a " + (i + 1) + "° nota do aluno: ");
				nota = leia.nextDouble();
				media += nota;
			}
			media = media / 4;
			System.out.println("Nome aluno: " + nome);
			System.out.println("Media do aluno: " + media);
			if(media >= 6) {
				System.out.println("Resultado: Aprovado");
				apro++;
			}else {
				System.out.println("Resultado: Reprovado\n");
			}
		}
		System.out.println("Alunos aprovados: " + apro);
	}

}


