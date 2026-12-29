package listaExtraDecisao2;

import java.util.Scanner;

public class ExtraDecisao2{
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        double num, n1, n2, n3, n4, media = 0, a = 0;
        
        System.out.println("Digite quantos números serão calculados para a media: ");
        System.out.println("[1] 2");
        System.out.println("[2] 3");
        System.out.println("[3] 4");
        num = leia.nextDouble();


        if(num == 1){
            System.out.println("Digite a Primeira nota:");
            n1 = leia.nextDouble();

            System.out.println("Digite a Segunda nota:");
            n2 = leia.nextDouble();

            media = (n1 + n2) / 2;

        }else if(num == 2){
            System.out.println("Digite a Primeira nota:");
            n1 = leia.nextDouble();

            System.out.println("Digite a Segunda nota:");
            n2 = leia.nextDouble();

            System.out.println("Digite a Terceira nota:");
            n3 = leia.nextDouble();

            media = (n1 + n2 + n3) / 3;

        }else if(num == 3){
            System.out.println("Digite a Primeira nota:");
            n1 = leia.nextDouble();

            System.out.println("Digite a Segunda nota:");
            n2 = leia.nextDouble();

            System.out.println("Digite a Terceira nota:");
            n3 = leia.nextDouble();

            System.out.println("Digite a Quarta nota:");
            n4 = leia.nextDouble();

            media = (n1 + n2 + n3 + n4) / 4;

        }else{
            System.out.println("Comando inválido, tente novamente!");
            a = 1;
        }
        if(a == 1){

        }else{
            System.out.println("Media: " + media);
        }

    }
}