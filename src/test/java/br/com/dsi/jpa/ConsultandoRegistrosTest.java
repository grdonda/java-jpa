package br.com.dsi.jpa;

import org.junit.Assert;
import org.junit.Test;

public class ConsultandoRegistrosTest extends EntityManagerTest {

    @Test
    public void buscarPorIdentificador() {
        Produto produto = entityManager.find(Produto.class, 1);

        // sei que o produto com id 1 existe, então não deve ser nulo
        Assert.assertNotNull(produto);
    }

    @Test
    public void buscarPorIdentificadorAlterandoNome(){
        Produto produto = entityManager.find(Produto.class, 1);
        produto.setNome("Donda");

        // o produto foi alterado, mas ainda não foi persistido no banco de dados
        Assert.assertEquals("Donda", produto.getNome());

        // volta ao estado original do banco de dados
        entityManager.refresh(produto);

        // agora o produto deve ter o nome original
        Assert.assertEquals("Camiseta", produto.getNome());
    }
}
