package br.senai.poo.avaliacao;

public class Eletronico extends Produto {

    private static Integer proximoId = 1;
    private CategoriaProdutoEnum categoria;
    private Integer id;


    public Eletronico(String nome, Integer codigo, Double preco, CategoriaProdutoEnum categoria) {
        super(nome, codigo, preco);
        this.categoria = categoria;
        this.id = proximoId++;
    }

    public Integer getId() {
        return id;
    }

    public CategoriaProdutoEnum getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaProdutoEnum categoria) {
        this.categoria = categoria;
    }

    @Override
    public String exibirInformacoes() {
        return "ID: " + getId() + "\nNome: " + getNome() + "\nCódigo: " + getCodigo() + "\nPreço: " + getPreco() + "\nCategoria: " + getCategoria();
    }

    @Override
    public String exibirInformacoes(Boolean detalhado) {
        if (detalhado) {
            return "Eletrônico " + getId() + ": " + getNome() + "\nCódigo: " + getCodigo() + "\nPreço: " + getPreco() + "\nCategoria: " + getCategoria();
        }
        return getNome();
    }
}