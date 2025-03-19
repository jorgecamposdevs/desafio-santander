# Cadastre Aqui API

## Descrição

A API "Cadastre Aqui" é uma aplicação moderna desenvolvida com o Spring Boot que permite o gerenciamento de cadastros de forma eficiente e segura. Utilizando as melhores práticas de mercado, esta API é projetada para ser escalável, fácil de manter e integrada a sistemas diversos.

## Tecnologias Utilizadas

- **Spring Boot**
    - `spring-boot-starter-data-mongodb`: Para integração com o MongoDB.
    - `spring-boot-starter-web`: Para desenvolvimento de aplicações web.
    - `spring-boot-starter-security`: Para implementar segurança na API.
    - `springdoc-openapi-starter-webmvc-ui`: Para documentação da API utilizando OpenAPI.
    - `spring-boot-starter-test`: Framework de testes para garantir a qualidade do código.

- **ModelMapper**
    - `modelmapper`: Facilita a conversão entre objetos de diferentes tipos.

- **Validação**
    - `hibernate-validator`: Para implementar validações nos dados de entrada.

- **Lombok**
    - `lombok`: Para reduzir o boilerplate de código, gerando getters, setters e construtores automaticamente.

- **JUnit**
    - `junit-platform-launcher`: Para execução de testes unitários.

## Melhores Práticas

1. **Documentação**:
    - Utilize o `springdoc-openapi` para gerar a documentação da API automaticamente. Acesse a documentação em `/swagger-ui.html`.

2. **Segurança**:
    - Configure a segurança da API com `spring-boot-starter-security` para proteger endpoints sensíveis.
    - Utilize autenticação e autorização adequadas.

3. **Validação de Dados**:
    - Utilize o `hibernate-validator` para garantir que os dados recebidos estejam em conformidade com as regras de negócio.

4. **Testes**:
    - Escreva testes unitários e de integração utilizando `spring-boot-starter-test` e JUnit para garantir que a aplicação funciona como esperado.

5. **Estrutura do Código**:
    - Organize o código em pacotes distintos (por exemplo, `controllers`, `services`, `repositories`) para melhor manutenção e clareza.

6. **Tratamento de Erros**:
    - Implemente um tratamento de erros global para fornecer respostas consistentes em caso de falhas.

7. **Configuração Externa**:
    - Utilize arquivos de configuração (como `application.properties` ou `application.yml`) para gerenciar propriedades da aplicação, permitindo configurações de ambiente diferentes.

## Como Executar

1. Clone o repositório:
   ```bash
   git@github.com:jorgecamposdevs/exam-management-system.git