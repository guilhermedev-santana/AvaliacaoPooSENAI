
package br.senai.poo.avaliacao;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class LojaTest {

    private Loja loja;

    @BeforeEach
    public void configurar() {
        loja = new Loja();
    }

    // Teste 1: Adicionar produto com sucesso
    @Test
    public void testarAdicionarProduto() {

        Eletronico eletronico = new Eletronico(
                "iPhone 15",
                101,
                4500.0,
                CategoriaProdutoEnum.SMARTPHONE
        );

        loja.adicionarProduto(eletronico);

        assertEquals(1, loja.listarProdutos().size());
    }

    // Teste 2: Impedir código duplicado
    @Test
    public void testarCodigoDuplicado() {

        Eletronico primeiro = new Eletronico(
                "iPhone 15",
                101,
                4500.0,
                CategoriaProdutoEnum.SMARTPHONE
        );

        Eletronico segundo = new Eletronico(
                "Samsung S24",
                101,
                3800.0,
                CategoriaProdutoEnum.SMARTPHONE
        );

        loja.adicionarProduto(primeiro);

        assertThrows(IllegalArgumentException.class, () -> {
            loja.adicionarProduto(segundo);
        });

        assertEquals(1, loja.listarProdutos().size());
    }

    // Teste 3: Buscar produto existente
    @Test
    public void testarBuscarProdutoExistente() {

        Eletronico eletronico = new Eletronico(
                "Notebook Dell",
                102,
                5200.0,
                CategoriaProdutoEnum.NOTEBOOK
        );

        loja.adicionarProduto(eletronico);

        String resultado = loja.buscarPorNome("Notebook Dell");

        assertTrue(resultado.contains("Notebook Dell"));
    }

    // Teste 4: Buscar produto inexistente
    @Test
    public void testarBuscarProdutoInexistente() {

        Eletronico eletronico = new Eletronico(
                "Notebook Dell",
                103,
                5200.0,
                CategoriaProdutoEnum.NOTEBOOK
        );

        loja.adicionarProduto(eletronico);

        String resultado = loja.buscarPorNome("PlayStation 5");

        assertEquals("Produto não encontrado", resultado);
    }
}
