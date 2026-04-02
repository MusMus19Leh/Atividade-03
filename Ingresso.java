package com.mycompany.showthe;
public class Ingresso {
    protected double valor;

    public Ingresso(double valor) {
        this.valor = valor;
    }

    public void imprimirValor(){
        System.out.println("Valor do ingresso: R$" + this.valor);
    }
}
