package br.com.etechas.models;

public class Produto {
    private String descricao;
    private String genero;
    private int estoquedisponivel;
    private double precoCusto;
    private double precoVenda;

  //Get and Set
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEstoquedisponivel() {
        return estoquedisponivel;
    }

    public void setEstoquedisponivel(int estoquedisponivel) {
        this.estoquedisponivel = estoquedisponivel;
    }

    public double getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }



    public void comprar(int qtde)
   {
        estoquedisponivel += qtde;

   }

   public void vender(int qtde)
   {
         if(qtde <= estoquedisponivel){
             estoquedisponivel -= qtde;
         }
         else {
             System.out.println("Estoque insuficiente para a venda");
         }

   }

   public void calcularPrecoVenda()
   {
        precoCusto += precoCusto * 0.1;


   }

   //Construtor

    public Produto(String descricao, String genero, int estoquedisponivel, double precoCusto, double precoVenda) {
        this.descricao = descricao;
        this.genero = genero;
        this.estoquedisponivel = estoquedisponivel;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
    }
}
