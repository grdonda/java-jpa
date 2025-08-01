# Java JPA com MySQL
configurações minimas para rodar este projeto java com jpa

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)

## requisitos
- [Java JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou superior instalado
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) instalado e rodando

### Importante
Existem varios videos mostrando como realizar a instalação e configuração das variaveis de ambiente do Java JDK, caso você não tenha o Java instalado, recomendo que veja um desses videos.  
Outro ponto importante é que o Java instalado local é devido ao aprendizado que estamos fazendo. Estudo do java exige a instalação local para rodar e debugar as rotinas/programas durante o estudo.
Contudo, poderia ser um container com SDK integrado aos serviços do docker compose para rodar essa "stack".

### Docker
vide a pasta `docker` neste projeto para mais informações.


# Etapas usadas neste projeto
- criação do projeto em branco do tipo Maven usando IntelliJ IDEA
- criação do arquivo `pom.xml` com as dependências necessárias
- criação do arquifo `META-INF\persistence.xml` com as configurações do JPA

## pom.xml:
Arquivo de configuração do Maven (pom.xml), onde estão as dependências necessárias para o projeto.

```xml
    <!-- dependencias necessárias para o projeto -->
    <dependencies>
        <dependency>
            <groupId>org.hibernate</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>5.4.32.Final</version>
        </dependency>

        <!-- https://mvnrepository.com/artifact/com.mysql/mysql-connector-j -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <version>9.3.0</version>
        </dependency>

        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
```

## persistence.xml:
Para projetos que não utilizam Spring Boot, a configuração do JPA pode ser feita em um arquivo persistence.xml dentro da pasta META-INF.

```xml
<?xml version="1.0" encoding="utf-8" ?>
<persistence version="2.2"
             xmlns="http://xmlns.jcp.org/xml/ns/persistence"
             xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
             xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/persistence
                                 http://xmlns.jcp.org/xml/ns/persistence/persistence_2_2.xsd">


    <persistence-unit name="java-jpa">
        <properties>
            <!-- verifique os dados configurados no docker/docker-compose.yml neste projeto -->
            <!-- atente-se jdbc:mysql://mysql:3306/mydb_java_jpa, onde //mysql é o nome do serviço do docker-compose, -->
            <!-- e mydb_java_jpa é o nome do banco de dados configurado no docker-compose.yml -->
            <property name="javax.persistence.jdbc.url"
                      value="jdbc:mysql://localhost:3306/mydb_java_jpa?createDatabaseIfNotExist=true&amp;useTimeZone=true&amp;useSSL=false&amp;serverTimezone=UTC&amp;allowPublicKeyRetrieval=true"/>

            <property name="javax.persistence.jdbc.user" value="root"/>
            <property name="javax.persistence.jdbc.password" value="root"/>
            <property name="javax.persistence.jdbc.driver" value="com.mysql.cj.jdbc.Driver"/>

            <!-- carregando o arquivo de inserção de dados -->
            <property name="javax.persistence.schema-generation.database.action" value="drop-and-create"/>
            <property name="javax.persistence.sql-load-script-source" value="META-INF/db/start.sql"/>

            <property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
            <property name="hibernate.hbm2ddl.auto" value="update"/>
            <property name="hibernate.show_sql" value="true"/>
            <property name="hibernate.format_sql" value="true"/>
        </properties>
    </persistence-unit>
</persistence>

```