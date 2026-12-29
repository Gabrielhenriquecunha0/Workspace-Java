package listaJ;

import java.util.Scanner;

public class J3 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		String sx, resp, pesq;
		double m, f, s, n, totalP;
		m = 0;
		f = 0;
		s = 0;
		n = 0;
		totalP = 0;
		while(true) {
			System.out.println("Insira o seu sexo:");
			System.out.println("Masculino = m; Feminino = f");
			sx = leia.next();
			
			if(sx.equals("m")) {
				m++;
			}
			if(sx.equals("f")) {
				f++;
			}
			
			System.out.println("\n");
			System.out.println("Você está gostando do novo produto lançado?");
			System.out.println("Gostou = 'sim'; Não gostou = 'nao'");
			pesq = leia.next();
			
			if(pesq.equals("sim")) {
				s++;
			}
			if(pesq.equals("nao")) {
				n++;
			}
			
			totalP++;
			
			System.out.println("Quer continuar pesquisando?");
			System.out.println("Sim = 'sim'; Não = 'nao'");
			resp = leia.next();
			if(resp.equals("nao")) {
				break;
			}
		}
		
		System.out.println("Número de pessoas que responderam sim: " + s);
		System.out.println("Número de pessoas que responderam nao: " + n);
		System.out.println("Porcentagem do sexo Masculino pesquisado: " + ((m / totalP) * 100.0) + "%");
		System.out.println("Porcentagem do sexo Feminino pesquisado: " + ((f / totalP) * 100.0) + "%");
	}

}
