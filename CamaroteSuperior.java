package com.mycompany.showthe;
public class CamaroteSuperior extends Vip {

    public CamaroteSuperior(int valorAdicional, int valor, String setor_Y) {
        super(valorAdicional, valor);
    }

    public double getValorAdicional() {
        return valorAdicional;
    }

    public double getValorCamaroteSuperior() {
        return valor + valorAdicional;
    }
   
    

   
}
