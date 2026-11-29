'package br.senai.poo.avaliacao;

import br.senai.poo.avaliacao.CategoriaProdutoEnum;
import br.senai.poo.avaliacao.Eletronico;
import br.senai.poo.avaliacao.IRegraLoja;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Loja implements IRegraLoja {
    private ArrayList<Eletronico> produtos;
    private Set<Integer> codigosCadastrados;

    public Loja() {
        produtos = new ArrayList<>();
        codigosCadastrados = new HashSet<>();
    }

    @Override
    public void adicionarProduto(Eletronico eletronico) {

        if (codigosCadastrados.contains(eletronico.getCodigo())) {
            throw new IllegalArgumentException("Código Duplicado!");
        }

        Integer quantidade = 0;
        for (Eletronico e : produtos) {
            quantidade++;
        }

        if (quantidade > eletronico.getCategoria().getLimiteMaximo()) {
            throw new IllegalArgumentException("Limite da categoria atingida");
        }
        produtos.add(eletronico);
        codigosCadastrados.add(eletronico.getCodigo());
        System.out.println("Produto cadastrado.");
    }

    @Override
    public List<Eletronico> listarProdutos() {
        if (produtos.isEmpty() || produtos == null) {
            throw new IllegalArgumentException("Nenhum Produto cadastrado");
        }
        return produtos;
    }

    @Override
    public List<Eletronico> buscarPorCategoria(CategoriaProdutoEnum categoria) {
        if (produtos.isEmpty() || produtos == null) {
            throw new IllegalArgumentException("Nenhum Produto cadastrado");
        }
        for (Eletronico e : produtos) {
            if (e.getCategoria() == categoria) {
                return produtos;
            }
        }
        System.out.println("Produto não encontrado");
        return null;
    }

    @Override
    public String buscarPorNome(String nome) {
        if (produtos.isEmpty() || produtos == null) {
            throw new IllegalArgumentException("Nenhum Produto cadastrado");
        }
        for (Eletronico e : produtos) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                return e.exibirInformacoes();
            }
        }
        return "Produto não encontrado";
    }
}