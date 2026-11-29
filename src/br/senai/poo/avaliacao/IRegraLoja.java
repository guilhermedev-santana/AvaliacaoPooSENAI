package br.senai.poo.avaliacao;

import java.util.ArrayList;
import java.util.List;

public interface IRegraLoja {
    void adicionarProduto(Eletronico eletronico);

    List<Eletronico> listarProdutos();

    List<Eletronico> buscarPorCategoria(CategoriaProdutoEnum categoria);

    String buscarPorNome(String nome);
}
