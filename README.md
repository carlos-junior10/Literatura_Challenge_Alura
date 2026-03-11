# 📚 LiterAlura - Catálogo de Livros

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)

## 📝 Descrição
O **LiterAlura** é uma aplicação backend desenvolvida em Java com o framework Spring Boot. O objetivo do projeto é construir um catálogo interativo de livros que consome dados da [Gutendex API](https://gutendex.com/) (baseada no Projeto Gutenberg), processa as informações em formato JSON e as armazena em um banco de dados relacional (PostgreSQL) para consultas rápidas e persistentes.

## ⚙️ Funcionalidades Interativas (Console)
O sistema apresenta um menu interativo com as seguintes opções:
1. **Buscar livro pelo título:** Realiza uma requisição HTTP à API Gutendex, converte os dados, associa o autor e salva no banco de dados.
2. **Listar livros registrados:** Retorna todos os livros já persistidos no banco local.
3. **Listar autores registrados:** Retorna a lista de autores salvos, evitando duplicidade de cadastros.
4. **Listar autores vivos em um determinado ano:** Utiliza *Derived Queries / JPQL* para filtrar autores com base no ano de nascimento e falecimento.
5. **Listar livros por idioma:** Filtra o catálogo local pelos idiomas armazenados (ex: `en`, `pt`, `es`, `fr`).

## 🛠️ Tecnologias e Padrões Utilizados
- **Java 17+**: Uso de Records, Switch Expressions e manipulação de Streams.
- **Spring Boot**: Facilitação da configuração inicial e injeção de dependências (`@Autowired`).
- **Spring Data JPA & Hibernate**: Mapeamento Objeto-Relacional (ORM) com `@Entity`, `@Table`, `@OneToMany` e `@ManyToOne`.
- **PostgreSQL**: Banco de dados relacional para persistência dos dados.
- **Jackson (ObjectMapper)**: Desserialização de JSON nativa no ecossistema Spring através da anotação `@JsonAlias`.
- **HttpClient API**: Realização de requisições web modernas.

## 🚀 Como executar o projeto

1. Certifique-se de ter o PostgreSQL rodando localmente na porta `5432`.
2. Crie um banco de dados vazio chamado `literalura`.
3. Altere o arquivo `src/main/resources/application.properties` com o seu `username` e `password` do Postgres.
4. Execute o arquivo `LiterAluraApplication.java` na sua IDE. O Hibernate criará as tabelas `livros` e `autores` automaticamente.

## 👨‍💻 Autor

**Carlos Junior**
- Estudante de Ciência da Computação e Análise de Sistemas


[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/SEU_LINKEDIN/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/SEU_USUARIO/)