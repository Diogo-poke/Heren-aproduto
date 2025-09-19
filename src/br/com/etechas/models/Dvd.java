package br.com.etechas.models;

public class Dvd  extends Produto{
    private String diretor;
    private String duracao;
    private String censura;

    public Dvd(String descricao, String genero, int estoquedisponivel, double precoCusto, double precoVenda) {
        super(descricao, genero, estoquedisponivel, precoCusto, precoVenda);
    }


    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String getCensura() {
        return censura;
    }

    public void setCensura(String censura) {
        this.censura = censura;
    }


    public void listarProduto()
    {
      super

    }

    public void calcularPrecoVenda(double cotacaoDolar)
    {
        cotacaoDolar = 5.31;
        double precoVenda = getPrecoVenda() * cotacaoDolar;
         setPrecoVenda(precoVenda);
    }


}
