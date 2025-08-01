package br.com.dsi.jpa;

import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;

public class OperacoesComTransacoesTest extends EntityManagerTest {

    @Test
    public void inserirProduto() {

        // Cria um produto
        Produto produto = new Produto();
        produto.setId(5);
        produto.setNome("Camisetas");
        produto.setDescricao("Camisetas aleatorias");
        produto.setPreco(new BigDecimal("99.90"));

        // Inicia uma transação, persiste o produto e finaliza a transação
        entityManager.getTransaction().begin();
        // Persistindo o produto no banco de dados, mas aguardando o commit para efetivar
        entityManager.persist(produto);
        entityManager.getTransaction().commit();

        // limpando a memória do EntityManager para que a busca realmente traga do banco de dados
        entityManager.clear();

        Produto produtoVerificado = entityManager.find(Produto.class, produto.getId());
        Assert.assertNotNull(produtoVerificado);
        Assert.assertEquals("Camisetas", produtoVerificado.getNome());
    }

    @Test
    public void inserirProdutoUsandoMerge() {

        // Cria um produto
        Produto produto = new Produto();
        produto.setId(50); // pq sei que não existe o produto com ‘id’ 50, então ele vai criar
        produto.setNome("Microfone");
        produto.setDescricao("Melhor qualidade de som");
        produto.setPreco(new BigDecimal("99.90"));

        // Inicia uma transação, persiste o produto e finaliza a transação
        entityManager.getTransaction().begin();
        // Persistindo o produto no banco de dados, mas aguardando o commit para efetivar
        entityManager.merge(produto);
        entityManager.getTransaction().commit();

        // limpando a memória do EntityManager para que a busca realmente traga do banco de dados
        entityManager.clear();

        Produto produtoVerificado = entityManager.find(Produto.class, produto.getId());
        Assert.assertNotNull(produtoVerificado);
        Assert.assertEquals("Microfone", produtoVerificado.getNome());
    }

    @Test
    public void atualizarProduto() {
        // neste formato, crio um produto e mergeio com existente, assim ele vai atualizar
        Produto produto = new Produto();
        produto.setId(3);
        produto.setNome("Camisetas extras");
        produto.setDescricao("Camisetas aleatórias");
        produto.setPreco(new BigDecimal("99.90"));

        entityManager.getTransaction().begin();
        entityManager.merge(produto);
        entityManager.getTransaction().commit();

        entityManager.clear();

        Produto produtoVerificado = entityManager.find(Produto.class, produto.getId());
        Assert.assertNotNull(produtoVerificado);
        Assert.assertEquals("Camisetas extras", produtoVerificado.getNome());
    }

    @Test
    public void atualizarProdutoGerenciado() {

        // para atualizar, precisamos conhecer o produto
        Produto produto = entityManager.find(Produto.class, 1);

        // verificando o valor atual do produto
        Assert.assertEquals(new BigDecimal("29.90"), produto.getPreco());

        // atualizando os dados do produto
        produto.setPreco(new BigDecimal("199.20"));

        entityManager.getTransaction().begin();
        entityManager.merge(produto);
        entityManager.getTransaction().commit();

        // na atualização, precisa limpar a memória
        entityManager.clear();

        // verificando o valor atualizado do produto
        Assert.assertNotNull(produto);
        Assert.assertEquals(new BigDecimal("199.20"), produto.getPreco());
    }

    @Test
    public void removerProduto() {
        // para remover, primeiro devemos encontrar
        Produto produto = entityManager.find(Produto.class, 3);
        // assert para verificar se o produto existe
        Assert.assertNotNull(produto);

        entityManager.getTransaction().begin();
        entityManager.remove(produto);
        entityManager.getTransaction().commit();

        Produto produtoParaVerificar = entityManager.find(Produto.class, 3);
        Assert.assertNull(produtoParaVerificar);
    }

    @Test
    public void abrirEFecharTransacao() {
        // Inicia uma transação
        entityManager.getTransaction().begin();

        Produto produto = entityManager.find(Produto.class, 4);
        Assert.assertEquals("Jaqueta de Couro", produto.getNome());

        produto.setNome("Camiseta Nova");

        // Finaliza a transação
        entityManager.getTransaction().commit();

        // atualiza o estado do produto no banco de dados
        entityManager.refresh(produto);
        // Verifica se o nome foi alterado no banco de dados
        Assert.assertEquals("Camiseta Nova", produto.getNome());
    }
}
