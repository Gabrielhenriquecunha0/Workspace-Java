package listaA;

import java.util.Scanner;

public class A7 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double horas, vel, dist, ltUsados;
		System.out.println("Insira o tempo da viagem em horas: ");
		horas = leia.nextDouble();
		System.out.println("Insira a velocidade em Km/h");
		vel = leia.nextDouble();
		dist = (horas * vel);
		ltUsados = (dist / 12);
		System.out.println("Velocidade Média:" + vel + "km/h");
		System.out.println("Tempo de viagem:" + horas + "H");
		System.out.println("Distância de viagem:" + dist + "Km");
		System.out.println("Litros de gasolina usados:" + ltUsados + "L");
	}

}
