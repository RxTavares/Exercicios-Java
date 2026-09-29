package Estrutura_Repeticao;

public class Soma_0_100 {

    static void main() {

        int soma = 0;
        int i = 1;

        while (i <= 100) {
            soma += i;
            i++;
        }

        System.out.println("Soma: " + soma);
    }
}
