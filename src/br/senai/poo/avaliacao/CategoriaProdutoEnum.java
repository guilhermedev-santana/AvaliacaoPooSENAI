package br.senai.poo.avaliacao;

public enum CategoriaProdutoEnum {
    SMARTPHONE(3), NOTEBOOK(2), PERIFERICO(5);

    private Integer limiteMaximo;

    CategoriaProdutoEnum(Integer limiteMaximo) {
        this.limiteMaximo = limiteMaximo;
    }

    public Integer getLimiteMaximo() {
        return limiteMaximo;
    }
}
