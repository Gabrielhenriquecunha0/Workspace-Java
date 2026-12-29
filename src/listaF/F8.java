package listaF;

import java.util.Scanner;

public class F8 {

public static void main(String[] args){
        Scanner leia = new Scanner(System.in);
        double a, b, c, maior, meio, menor;
        System.out.println("Digite o 1° número");
        a = leia.nextDouble();
        System.out.println("Digite o 2° número");
        b = leia.nextDouble();
        System.out.println("Digite o 3° número");
        c = leia.nextDouble();
        
        if(a <= b) {
            if(b <= c) {
                menor = a;
                meio = b;
                maior = c;
            }else {
                if(a <= c) {
                    menor = a;
                    meio = c;
                    maior = b;
                }else {
                    menor = c;
                    meio = a;
                    maior = b;
                }
            }
        }else{
            if(a <= c) {
                menor = b;
                meio = a;
                maior = c;
            }else {
                if(b <= c) {
                    menor = b;
                    meio = c;
                    maior = a;
                }else {
                    menor = c;
                    meio = b;
                    maior = a;
                }
            }
        }
        
        System.out.println("Menor: " + menor);
        System.out.println("Meio: " + meio);
        System.out.println("Maior: " + maior);
    }	
}
