package listaAExtra;

import java.util.Scanner;

public class A2Extra {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double eleitores, vv, vn, vb, pvv, pvn, pvb;
		System.out.println("Digite o número total de eleitores no municipio: ");
		eleitores = leia.nextDouble();
		System.out.println("Digite o numero de votos validos");
		vv = leia.nextDouble();
		System.out.println("Digite o numero de votos nulos");
		vn = leia.nextDouble();
		System.out.println("Digite o numero de votos em branco");
		vb = leia.nextDouble();
		pvv = ((vv / eleitores) * 100);
		pvn = ((vn / eleitores) * 100);
		pvb = ((vb / eleitores) * 100);
		System.out.println("Número total de eleitores:" + eleitores + "%");
		System.out.println("Percentual de votos validos:" + pvv + "%");
		System.out.println("percentual de votos nulos:" + pvn + "%");
		System.out.println("Percentual de votos em branco:" + pvb + "%");
	}

}
