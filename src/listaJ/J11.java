package listaJ;

import java.util.Scanner;

public class j11{
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        int i = 1, num, res = 1;

        System.out.println("<--- Calculadora de Fatorial --->");
        System.out.println("Insira algum número inteiro:");
        num = leia.nextInt();

        while(i <= num){
            res = res * i;
            
            i++;
        }
        System.out.println("Processando os Dados...");
        System.out.println("Resultado: " + res);
    }
}