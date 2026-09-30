package Exercicios_Metodos;

import javax.swing.*;
import java.util.Scanner;
public class Palidromo {

    static void main() {

        Scanner word = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String palavra = word.nextLine().toLowerCase();

        String invertida = new StringBuilder(palavra).reverse().toString();

        if(palavra.equals(invertida)){
        System.out.println("É um palidromo!");
        }

    }
}
