package br.com.etechas.models;

public class  Cd  extends Produto{
    private String artista;
    private String gravadora;
    private String paisOrigem;

    public Cd(String descricao, String genero, int estoquedisponivel, double precoCusto, double precoVenda) {
        super(descricao, genero, estoquedisponivel, precoCusto, precoVenda);


    }


    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGravadora() {
        return gravadora;
    }

    public void setGravadora(String gravadora) {
        this.gravadora = gravadora;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }

    public void listarProduto()
    {
        System.out.println("Artista" + artista);
        System.out.println("Gravadora" +  gravadora);
        System.out.println("Pais de Origem" +  paisOrigem);
    }

    public void  calcularPrecoVenda()
    {

        double precoVenda = getPrecoCusto() * 0.15;
        setPrecoCusto(precoVenda);

    }


}

