package listaAExtra2;

import java.util.Scanner;

public class A3Extra2 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		double disP, gasoG, media;
		System.out.println("digite a distancia que o carro percorreu(Km/h): ");
		disP = leia.nextDouble();
		System.out.println("digite a gasolina gasta pelo carro(L): ");
		gasoG = leia.nextDouble();
		
		media = (disP / gasoG);
		System.out.println("A média do consumo médio por km:"+ media);
	}
}