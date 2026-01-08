# BeHOH Events API

API robusta para gestão de eventos, inscrições e controlo de entrada, desenvolvida como parte do desafio técnico BeHOH.

## 🚀 Requisitos

1. Java JDK 21

2. PostgreSQL 15+
3. Docker (Obrigatório para execução via Docker Compose)

## 🛠️ Como Executar a Aplicação

1. **Via Docker (Recomendado)**  

    Esta é a forma mais rápida, pois já configura a API e o banco de dados PostgreSQL com todas as variáveis de ambiente necessárias.

    * Pré-requisito: Docker e Docker Compose instalados.
    
    * Comando:
        ```bash
        docker compose up -d
        ```

    * Acesso: A API estará disponível em http://localhost:8080 e o banco de dados na porta 5433.

2. **Via Terminal (Execução Local)**  

    Use esta opção se desejar rodar apenas o Java na sua máquina e conectar a um banco de dados já existente.

    * Pré-requisito: JDK 21+ e PostgreSQL rodando.

    * Windows (PowerShell):
        ```bash 
        $env:DB_NAME="behoh-db"; $env:DB_USER="postgres"; $env:DB_PASSWORD="sua_senha"; .\mvnw spring-boot:run
        ```

    * Linux / macOS (Bash):
        ```bash
        export DB_NAME=behoh-db
        export DB_USER=postgres
        export DB_PASSWORD=sua_senha
        ./mvnw spring-boot:run
        ```

## 🧪 Como Executar os Testes

Para rodar todos os casos de testes:

```bash 
./mvnw test
 ```

## 🧠 Decisões de Arquitetura e Melhorias

* Count de Inscrições: Optei por realizar a contagem de inscritos via consulta direta no Repository (countByEventoId) em vez de utilizar um campo desnormalizado na entidade, pois é simples e não haverá problemas com counts em tabelas grandes no teste.  

* Conversão de DTOs no Service: As entidades são convertidas em DTOs na camada de Service. Isto garante que as associações Lazy-Loading sejam resolvidas dentro do contexto transacional (@Transactional), evitando a LazyInitializationException no Controller e mantendo o contrato da API desacoplado do modelo de base de dados.

* Mapeamento com MapStruct: Utilizei o MapStruct para o mapeamento entre Entidades e DTOs. A geração de código em tempo de compilação oferece performance superior a bibliotecas que usam reflexão e traz segurança de tipos ao projeto.

* Escalabilidade com Paginação: Todos os endpoints que retornam coleções implementam paginação nativa do Spring Data (Pageable). Isto protege a memória da aplicação contra grandes volumes de dados. Os parâmetros foram personalizados para português:

    - Página: pagina (ex: ?pagina=0)

    - Tamanho: quantidade (ex: ?quantidade=10)

    - Ordenação: ordenarPor (ex: ?ordenarPor=nome,asc)

* Validação Componível: As regras de negócio (limite de vagas, horários, etc.) foram isoladas em classes de Validators específicas através de interfaces. Isto facilita a manutenção e permite que novas regras sejam adicionadas seguindo o princípio Open/Closed (Aberto/Fechado).

## 🌟 Diferenciais Implementados

* Global Exception Handler: Implementação de @RestControllerAdvice para padronizar as respostas de erro em formato JSON, evitando a exposição de detalhes internos do servidor.

* Testes Automatizados: Cobertura de lógica de negócio com JUnit 5 e Mockito.

* Testes de Integração: Código implementado para testar fluxo de criar usuário, evento, inscrição e realizar entrada. Não consegui excecutar este teste.

* Configuração Pronta com Docker: A aplicação já vem configurada para rodar em containers. Com um único comando, o Docker baixa e configura tudo o que é necessário (Java, API e Banco de Dados), garantindo que o projeto funcione em qualquer máquina sem precisar instalar nada manualmente.

* Gestão de Reservas e Conversão: Implementação de um fluxo de reservas que permite ao usuário garantir uma vaga temporária. Inclui lógica para converter essas reservas em inscrições definitivas de forma atômica, garantindo a integridade dos dados e o controle de expiração.

* Integridade de Dados via Database Constraints: Além das validações em código, foram aplicadas Unique Constraints compostas no banco de dados para garantir a consistência dos dados mesmo em cenários de alta concorrência.

* Estratégia de Deleção Física: Optou-se pela deleção física de registros para manter o banco de dados enxuto, utilizando Cascade e validações de integridade referencial para impedir a remoção de eventos que possuam participantes ativos.