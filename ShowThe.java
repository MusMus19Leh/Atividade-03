package com.mycompany.showthe;
public class ShowThe {
    public static void main(String[] args) {
       Ingresso ing = new Ingresso(75);
       ing.imprimirValor();
       //estou colocando numeros aleatórios
       // tá na mão do teclado kakaka
       
       Normal nm = new Normal(46);
       nm.imprimeTipo();
       nm.imprimirValor();
       
       Vip vp = new Vip(47, 73);
        System.out.println("Valor VIP: R$" + vp.getValorVip());
        
       CamaroteInferior ci = new CamaroteInferior(47, 98, "Setor Y");
       ci.imprimirLocalizacao();
        System.out.println("Valor Camarote Inferior: R$" + ci.getValorVip());
        
       CamaroteSuperior cs = new CamaroteSuperior(39, 74, "Setor Y");
        System.out.println("Valor Camarote Superior: R$" + ci.getValorVip());
        
       
    }
}
