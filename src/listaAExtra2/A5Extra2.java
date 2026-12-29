package listaAExtra2;

import java.util.Scanner;

public class A5Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double nota1, nota1C, nota2, nota2C, nota3, nota3C, media;
		System.out.println("Digite a 1° nota do aluno");
		nota1 = leia.nextDouble();
		System.out.println("Digite a 2° nota do aluno");
		nota2 = leia.nextDouble();
		System.out.println("Digite a 3° nota do aluno");
		
		nota3 = leia.nextDouble();
		nota1C = (nota1 * 0.2);
		nota2C = (nota2 * 0.3);
		nota3C = (nota3 * 0.5);
		media = (nota1C + nota2C + nota3C);
		
		System.out.println("Média do aluno:" + media);
	}

}
