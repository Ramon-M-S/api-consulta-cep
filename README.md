# 📍 API de Consulta de CEP com Integração e Persistência

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![MySQL](https://img.shields.io/badge/MySQL-DB-blue)

## 📝 Sobre o Projeto
Este projeto é uma API RESTful desenvolvida como parte do meu portfólio de Back-End. O objetivo principal é demonstrar a capacidade de **integrar sistemas externos** e **persistir dados** em um banco relacional.

A aplicação recebe um CEP, consulta automaticamente a API pública do **ViaCEP** para obter os dados de endereço e salva um histórico dessa consulta no banco de dados **MySQL**.

## 🚀 Tecnologias Utilizadas
* **Java 17**
* **Spring Boot 3** (Framework principal)
* **Spring Data JPA** (Persistência de dados)
* **MySQL** (Banco de dados relacional)
* **OpenFeign** (Cliente HTTP declarativo para integração com APIs externas)
* **Lombok** (Redução de boilerplate code)
* **Maven** (Gerenciamento de dependências)

## ⚙️ Funcionalidades
- [x] **Endpoint de Consulta:** Recebe um CEP válido.
- [x] **Integração Externa:** Consome a API do ViaCEP para buscar Logradouro, Bairro, Cidade e UF.
- [x] **Persistência:** Salva cada consulta realizada na tabela `consulta_log` com data e hora.
- [x] **Tratamento de Dados:** Conversão de DTOs para Entidades.

## 🗄️ Estrutura do Banco de Dados
O projeto está configurado para criar automaticamente a tabela no MySQL (`ddl-auto=update`).

**Tabela: `consulta_log`**
| Campo | Tipo | Descrição |
| :--- | :--- | :--- |
| `id` | BIGINT | Chave primária (Auto Increment) |
| `cep` | VARCHAR | CEP consultado |
| `cidade` | VARCHAR | Cidade retornada |
| `estado` | VARCHAR | UF retornada |
| `data_consulta` | DATETIME | Data/Hora da requisição |

## 🛠️ Como Executar o Projeto

### Pré-requisitos
* Java 17 instalado.
* MySQL rodando na porta 3306.
* Maven instalado.

### Passo a Passo
1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/Ramon-M-S/api-consulta-cep.git
    ```
2.  **Configure o Banco de Dados:**
    Crie um banco de dados no MySQL chamado `cep_db` ou altere o arquivo `src/main/resources/application.properties` com suas credenciais:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/cep_db
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    ```
3.  **Execute a aplicação:**
    ```bash
    mvn spring-boot:run
    ```

## 🔌 Documentação da API

### Buscar Endereço
`GET /api/consultas/{cep}`

**Exemplo de Requisição:**
`GET http://localhost:8080/api/consultas/01001000`

**Exemplo de Resposta (200 OK):**
```json
{
  "cep": "01001-000",
  "logradouro": "Praça da Sé",
  "localidade": "São Paulo",
  "uf": "SP"
}
```

 👨‍💻 Autor  
Ramon Moreira da Silva




