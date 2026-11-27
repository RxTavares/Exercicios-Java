package Poo;

import java.security.PublicKey;

public class Pessoa {
    //Atributos - Campos do molde
    private String nome;
    private  String cpf;
    private int idade;
    private String whatsapp;

    //Tipos de construtores
    //construtor padrão - Cria o objeto com valores vazios , para eu preencher depois
    public Pessoa() {
        nome = "";
        cpf = "";
        idade = 0;
        whatsapp = "";
    }
    //construtor ja recebe parametros
     public Pessoa(String nome, String cpf, int idade, String whatsapp) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.whatsapp = whatsapp;
    }
    public Pessoa(String nome,int idade, String cpf, String whatsapp) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.whatsapp = whatsapp;
    }

    //metodos - Como as classes vão se comportar

    //Set - Altera o valor
    //Get - Pega o valor (Se tiver o return, retorna o valor que foi pego)

    /*
    1.Metodo sem retorno e sem parametro
    2.Metodo sem retorno e com parametro
    3.Metodo com retorno e sem parametro
    4.Metodo com retorno e com parametro
     */

    //2.
    public void setNome(String nome) {
        this.nome = nome;
    }
    //3.
    public String getNome() {
        return nome;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getCpf() {
        return cpf;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public int getIdade() {
        return idade;
    }
    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }
    public String getWhatsapp() {
        return whatsapp;
    }

    //1.
    public void apresentar (){
        System.out.println(nome);
        System.out.println(cpf);
        System.out.println(idade);
        System.out.println(whatsapp);
    }

    //4.
    public String getApresentacao(){
    return (nome+","+cpf+","+idade+","+whatsapp);
    }




}
