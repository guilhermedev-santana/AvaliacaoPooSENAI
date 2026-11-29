
package br.senai.poo.avaliacao;

public class Exemplo {

    public static void main(String[] args) {

        Loja loja = new Loja();

        // Cadastro dos produtos
        Eletronico e1 = new Eletronico("Notebook", 51365, 1982.99, CategoriaProdutoEnum.NOTEBOOK);
        Eletronico e2 = new Eletronico("Samsung", 51365, 2100.98, CategoriaProdutoEnum.SMARTPHONE);
        Eletronico e3 = new Eletronico("Iphone", 55464, 3689.99, CategoriaProdutoEnum.SMARTPHONE);
        Eletronico e4 = new Eletronico("Teclado", 32864, 230.99, CategoriaProdutoEnum.PERIFERICO);
        Eletronico e5 = new Eletronico("Monitor", 14563, 985.99, CategoriaProdutoEnum.NOTEBOOK);
        Eletronico e6 = new Eletronico("Mouse", 45695, 199.99, CategoriaProdutoEnum.PERIFERICO);

        loja.adicionarProduto(e1);
        loja.adicionarProduto(e2);
        loja.adicionarProduto(e3);
        loja.adicionarProduto(e4);
        loja.adicionarProduto(e5);
        loja.adicionarProduto(e6);

        // Informações detalhadas
        System.out.println("\n< INFORMAÇÕES DETALHADAS >");

        for (Eletronico e : loja.listarProdutos()) {
            System.out.println(e.exibirInformacoes(true));
            System.out.println("--------------------");
        }

        // Informações resumidas
        System.out.println("\n< INFORMAÇÕES SIMPLES >");

        for (Eletronico e : loja.listarProdutos()) {
            System.out.println(e.exibirInformacoes(false));
        }

        // Smartphones
        System.out.println("\n< INFORMAÇÕES SMARTPHONE >");

        for (Eletronico e : loja.buscarPorCategoria(CategoriaProdutoEnum.SMARTPHONE)) {
            System.out.println(e.exibirInformacoes());
        }

        // Notebooks
        System.out.println("\n< INFORMAÇÕES NOTEBOOK >");

        for (Eletronico e : loja.buscarPorCategoria(CategoriaProdutoEnum.NOTEBOOK)) {
            System.out.println(e.exibirInformacoes());
        }

        // Busca existente
        System.out.println("\n< BUSCA EXISTENTE >");
        System.out.println(loja.buscarPorNome("Iphone"));

        // Busca inexistente
        System.out.println("\n< BUSCA INEXISTENTE >");
        System.out.println(loja.buscarPorNome("PlayStation 5"));
    }
}
