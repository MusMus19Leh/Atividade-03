package com.mycompany.showthe;
public class Vip extends Ingresso {
    protected double valorAdicional;

    public Vip(double valorAdicional, double valor) {
        super(valor);
        this.valorAdicional = valorAdicional;
    }

    public double getValorVip(){
     return this.valor + this.valorAdicional;
    }
}
