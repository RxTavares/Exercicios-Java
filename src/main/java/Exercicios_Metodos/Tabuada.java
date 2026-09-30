package Exercicios_Metodos;

import java.util.Scanner;

public class Tabuada {

    static void main() {

        Scanner num = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int x = num.nextInt();

        multiplica(x);

    }
        public static void multiplica(int x) {
        System.out.println("Tabuada de: " +x) ;
        for(int i=0 ;i <= 10; i++){
            int y = x * i;
            System.out.println(x + " X " + i + " = " +y );
        }
    }
}

