package Exercicios_Metodos;

import java.util.Scanner;

public class Media_alunos {

            public static double media (double n1,double n2, double n3){
                return (n1 + n2 + n3)/3;
            }
     static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("Digite suas três notas: ");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();

        System.out.println("media: " + media(n1,n2,n3));
    }
}

