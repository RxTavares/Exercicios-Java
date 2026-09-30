package Estrutura_Repeticao;

import java.util.Scanner;

public class CountLetras {

    static void main(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        String palavra = sc.nextLine();

        int contador = 0;

        for(int i = 0; i < palavra.length(); i++){
            char letra = palavra.toLowerCase().charAt(i);
            if (letra == 'a'){
                contador++;
            }
        }
            System.out.println("A letra 'a' apareceu " + contador + " vezes ." );
    }
}

