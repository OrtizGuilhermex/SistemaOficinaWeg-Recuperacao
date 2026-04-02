# Sistema de Manutenção Oficina WEG

Sistema de gestão de ordens de serviço desenvolvido com **Spring Boot** e **H2 Database**, utilizando padrões de projeto para garantir escalabilidade e segurança

---

## Princípios SOLID Aplicados

Nesta refatoração, saimos de um código monolítico fortemente acoplado, pra uma arquitetura desacoplada:

### 1. SRP - Single Responsibility Principle

-**`OrdemServicoService`**: Única responsável pelas regras de negócio (quem pode abrir/fechar as Ordens de Serviço).
-**`MenuView`**: Responsável pela interface de console.
-**`Strategies`**: Cada classe de estratégia cuida apenas da captura de dados de uma opção específica do menu.

### 2. OCP - Open/Closed Principle

O sistema está aberto para extensões, mas fechado para modificações. Para adicionar um "Opcão 7", basta criar uma nova classe que implementa `MenuStrategy`. Não é necessário mexer no `Switch Case` da `MenuView`.

### 3. LSP - Liskov Substitution Principle

A `MenuView` interage com a interface `MenuStrategy`. Qualquer implementação (abrir, listar, encerrar) pode substituir a interface sem quebrar o comportamento do menu.

### 4. ISP - Interface Segregation Principle

A interface `MenuStrategy` é enxuta, contendo apenas o que é essencial para o funcionamento do menu: `getOpcao`, `getDescricao` e `executar`.

### 5. DIP - Dependency Inversion Principle

A `MenuView` não depende de classes concretas (como `AbrirOrdemServico`), mas sim da abstração `MenuStrategy`. O Pring injeta a lista de implementações automaticamente via construtor.

---

## Evolução da Arquitetura

A nova arquitetura resolve problemas críticos do código antigo:

-**Segurança e Integridade**: O uso de Spring Data JPA e H2 impede a perda de dados em vetores estáticos. As validações na camada de `Service` garantem que um Aluno não encerre um Ordem de Serviço e que IDs inexistentes não quebrem o sistema *(Fail Fast)*.

-**Manutenção**: No código antigo, qualquer erro exigia navegar em centenas de linhas. Agora, bugs de banco são resolvidos no `Repository`, bugs de interface na `View` e erros de regra na `Service`.

-**Escalabilidade**: O uso de strategies eliminou o "inferno de if/else", permitindo que o sistema cresça sem se tornar um emaranhado de condições.

---

## Como Rodar o Sistema

### Pré-requisitos

- Java 21
- Maven

### Passo a Passo

1. Clone o repositório
 
2. Sertifique-se que o arquivo `application.properties` está configurado para o banco H2:

```properties
spring.datasource.url=jdbc:h2:mem:oficinadb;DB_CLOSE_DELAY=-1
spring.h2.console.enabled=true
```

3. Execute a aplicação via terminal ou sua IDE favorita:
   
```Bash
mvn spring-boot:run
```

4. O sistema será populado automaticamente pelo `DataLoader` com:

   - **IDs 1 e 2**: Professores
   - **IDs 3 a 12**: Alunos

5. O menu aparecerá no console logo após a inicialização

---

### Console H2

Caso queira visualizar as tabelas graficamente, com o sistema rodando, acesse no seu navegador:

```
http://localhost:8080/h2-console
```

| Campo    | Valor                      |
|----------|----------------------------|
| Usuário  | `sa`                       |
| Senha    | *(vazio)*                  |
| JDBC URL | `jdbc:h2:mem:oficinadb`    |
