package listaI;

import java.util.Scanner;

public class I15{
    public static void main(String[]args){
        Scanner leia = new Scanner(System.in);
        int i, num, elev, numT;

        System.out.println("Digite o número: ");
        numT = leia.nextInt();
        num = numT;
        System.out.println("Elevado à: ");
        elev = leia.nextInt();


        for(i = 1; i < elev; i++){
            numT = numT * num;
        }

        System.out.println("Potência: " + numT);

    }
}