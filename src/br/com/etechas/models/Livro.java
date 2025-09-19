package br.com.etechas.models;

public class Livro extends Produto{
    private String autor;
    private  String editora ;
    private  String edicao;


    public Livro(String descricao, String genero, int estoquedisponivel, double precoCusto, double precoVenda) {
        super(descricao, genero, estoquedisponivel, precoCusto, precoVenda);
    }


    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }


    public void listarProduto()
    {
        System.out.println("Autor" + autor);
        System.out.println("Editora"  + editora) ;
        System.out.println("Ediçao" + edicao );
    }


}
