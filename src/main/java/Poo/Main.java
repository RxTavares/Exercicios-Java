package Poo;

import java.security.PublicKey;

public class Main {
     static void main(String[] args) {

      Pessoa p1 = new Pessoa();
      Pessoa p2 = new Pessoa("Rafael","000.000.000.00",25,"0000-0000");
      Pessoa p3 = new Pessoa("Sthefany",22,"000.000.000","000,000");

      p1.setNome("Rafael");
      p1.setCpf("000.000.000.00");
      p1.setIdade(25);
      p1.setWhatsapp("0000-0000");

      p1.apresentar();
      System.out.println(p1.getApresentacao());

    }
}
