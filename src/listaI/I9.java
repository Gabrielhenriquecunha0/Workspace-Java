package listaI;

import java.util.Scanner;

public class I9 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		int i, voto, mX, sA;
		mX = 0;
		sA = 0;
		for(i = 1; i <= 20; i++) {
			System.out.println("Qual filme você acha melho?");
			System.out.println("[1] Matrix");
			System.out.println("[2] Senhor dos aneis");
			voto = leia.nextInt();
			if(voto == 1) {
				mX += 1;
			}else if(voto == 2) {
				sA += 1;
			}
		}
		System.out.println("Votos em Matrix: " + mX);
		System.out.println("Votos em Senhor dos Anéis: " + sA);
		
		if(mX > sA) {
			System.out.println("Matrix ganhou a votação!");
		}
		if(mX < sA) {
			System.out.println("Senhor dos Anéis ganhou a votação!");
		}
		if(mX == sA) {
			System.out.println("A votação deu empate!");
		}
	}
	

}
