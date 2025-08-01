# docker
configurações minimas para rodar o projeto java com jpa

![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)

## requisitos
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) instalado e rodando

### docker-compose.yml
comandos para iniciar o docker através do docker-compose

```yaml
services:
    mysql:
        image: bitnami/mysql:latest
        container_name: java_jpa_mysql
        hostname: java_jpa_mysql.local
        environment:
            MYSQL_ROOT_PASSWORD: root
            MYSQL_DATABASE: mydb_java_jpa
            MYSQL_ALLOW_EMPTY_PASSWORD: no
            MYSQL_USER: user
            MYSQL_PASSWORD: password
        ports:
            - 3306:3306
        networks:
            - java_jpa_network

networks:
    java_jpa_network:
        driver: bridge
```


### Comandos docker
```bash
# Para subir o container
docker-compose -f "./docker-compose.yaml" up -d --remove-orphans

# Para parar o container
docker-compose -f "./docker-compose.yaml" down --remove-orphans

# Para ver os logs do container
docker-compose -f "./docker-compose.yaml" logs -f
```

### Observação
Usar o docker significa que você terá um container com o banco de dados instalado em um sistema operacional de acordo com a imagem usada na configuração do `docker-compose`.  
Neste momento, entenda que será necessário uma `IDE` para acessar o banco de dados e executar comandos, ou executar o comando docker para acessar o container e executar os comandos, pois como mencionado, o banco de dados e seus recursos estão instalados dentro do container.

### IDEs 

IDEs que podem acessar banco de dados
- [DBeaver](https://dbeaver.io/)
- [MySQL Workbench](https://www.mysql.com/products/workbench/)
- [HeidiSQL](https://www.heidisql.com/)
- [DataGrip](https://www.jetbrains.com/datagrip/)  
- etc

### Acessando o banco de dados
Estes comandos podem ser executados do seu terminal preferido
```bash
# Acessando o container
docker exec -it java_jpa_mysql bash
```
Uma vez dentro do container, você pode acessar o MySQL com o seguinte comando:

```bash
# Acessando o MySQL dentro do container
# comando mysql -u [user] -p[root_password] -h [host] [database]
mysql -u root -proot -h localhost mydb_java_jpa
```