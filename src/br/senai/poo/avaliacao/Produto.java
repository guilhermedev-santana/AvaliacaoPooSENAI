
package br.senai.poo.avaliacao;

public abstract class Produto {

    private String nome;
    private Integer codigo;
    private Double preco;

    public Produto(String nome, Integer codigo, Double preco) {
        this.nome = nome;
        setCodigo(codigo);
        setPreco(preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        if (preco == null || preco <= 0) {
            throw new IllegalArgumentException("Preço Inválido");
        }
        this.preco = preco;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        if (codigo == null || codigo <= 0) {
            throw new IllegalArgumentException("Código Inválido");
        }
        this.codigo = codigo;
    }

    public abstract String exibirInformacoes();

    public abstract String exibirInformacoes(Boolean detalhado);
}
