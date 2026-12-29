package listaAExtra;

import java.util.Scanner;

public class A1Extra {

	public static void main(String[] args) {
	Scanner leia = new Scanner(System.in);
	int num, suc, ant;
	System.out.println("Digite um número inteiro: ");
	num = leia.nextInt();
	suc = (num + 1);
	ant = (num - 1);
	System.out.println("Número digitado:" + num);
	System.out.println("Sucessor do número:" + suc);
	System.out.println("Antessecor do número:" + ant);
	}

}
