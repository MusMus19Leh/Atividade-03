package com.mycompany.showthe;
public class CamaroteInferior extends Vip{
    public String localizacao;

    public CamaroteInferior(int par, int valorAdicional, String localizacao) {
        super(valorAdicional, valor);
        this.localizacao = localizacao;
    }

    public String getLocalizacao() {
        return localizacao;
    }
    
    public void imprimirLocalizacao(){
        System.out.println("Localização:" + this.localizacao);
    }
}
