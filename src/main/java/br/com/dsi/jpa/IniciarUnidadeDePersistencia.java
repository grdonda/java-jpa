package br.com.dsi.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class IniciarUnidadeDePersistencia {
    public static void main(String[] args) {
        // mesmo nome do persistence-unit do arquivo persistence.xml
        // que está na pasta src/main/resources/META-INF
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("java-jpa");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        // testes podem ser realizados aqui
        // exemplo de buscar um produto pelo ID
        Produto produto = entityManager.find(Produto.class, 1);
        System.out.println("Produto encontrado: " + produto.getNome());

        entityManager.close();
        entityManagerFactory.close();
    }
}
