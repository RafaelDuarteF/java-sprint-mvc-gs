# Global Solution 2025 - Upskilling Platform API

### Grupo:

Rafael Duarte de Freitas - 558644 <br>
Rafael Gaspar Bragança Martins - 557228<br>
Pedro Almeida e Camacho - 556831

API RESTful em Java com Spring Boot que apoia planos de upskilling e reskilling alinhados ao "Futuro do Trabalho" (2030+). A plataforma promove competencias ligadas aos ODS 4 (Educacao de Qualidade), 8 (Trabalho Decente), 9 (Inovacao) e 10 (Reducao das Desigualdades), fornecendo trilhas e matriculas conectadas a tecnologias emergentes e soft skills humanizadas.

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web, Spring Data JPA, Bean Validation
- Banco em memoria H2
- Maven 3.9+

## Como executar

1. Configure o Java 17 e o Maven na maquina.
2. Instale as dependencias e execute os testes:
   ```powershell
   mvn clean install
   ```
3. Levante a aplicacao:
   ```powershell
   mvn spring-boot:run
   ```
4. A API ficara disponivel em `http://localhost:8080`.
5. Console H2 em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:upskilldb`, usuario `sa`, sem senha).

## Estrutura de camadas

- `controller`: expoe endpoints REST.
- `service`: regras de negocio, validacoes e orquestracao.
- `repository`: acesso a dados com Spring Data JPA.
- `domain.model`: entidades e enums do dominio.
- `api.dto`: objetos de transferencia para requisicoes e respostas.
- `api.exception`: excecoes customizadas e tratamento padrao.

## Endpoints principais

### Usuarios (`/api/usuarios`)

- `GET /api/usuarios` lista usuarios.
- `GET /api/usuarios/{id}` busca por id.
- `POST /api/usuarios` cria novo usuario.
  ```json
  {
    "nome": "Joao Silva",
    "email": "joao.silva@example.com",
    "areaAtuacao": "Tecnologia",
    "nivelCarreira": "INTERMEDIARIO"
  }
  ```
- `PUT /api/usuarios/{id}` atualiza usuario.
- `DELETE /api/usuarios/{id}` remove usuario.

### Trilhas (`/api/trilhas`)

- `GET /api/trilhas` lista trilhas.
- `GET /api/trilhas/{id}` busca por id.
- `POST /api/trilhas` cria trilha com competencias relacionadas.
  ```json
  {
    "nome": "Analytics para ODS",
    "descricao": "Uso de dados para medir impacto social",
    "nivel": "INICIANTE",
    "cargaHoraria": 24,
    "focoPrincipal": "Dados",
    "competenciaIds": [1, 2]
  }
  ```
- `PUT /api/trilhas/{id}` atualiza trilha.
- `DELETE /api/trilhas/{id}` remove trilha.

### Competencias (`/api/competencias`)

- `GET /api/competencias` lista competencias mapeadas.
- `GET /api/competencias/{id}` detalha competencia.

### Matriculas (`/api/matriculas`)

- `GET /api/matriculas` lista matriculas e status.
- `GET /api/matriculas/{id}` detalha matricula.
- `POST /api/matriculas` cria matricula.
  ```json
  {
    "usuarioId": 1,
    "trilhaId": 2,
    "status": "INSCRITA"
  }
  ```
- `PATCH /api/matriculas/{id}/status` atualiza status.
  ```json
  {
    "status": "EM_ANDAMENTO"
  }
  ```
- `DELETE /api/matriculas/{id}` remove matricula.

## Validacao e erros

- Bean Validation garante padroes de dados (`@NotBlank`, `@Email`, `@Min`, etc.).
- `@RestControllerAdvice` centraliza mensagens amigaveis (400, 404, 422, 500).
- Duplicidades (email de usuario ou nome de trilha) retornam 422.

## Documentacao OpenAPI

- Swagger UI em `http://localhost:8080/swagger-ui/index.html` com resumo de cada endpoint, retornos e modelos.
- Esquema JSON em `http://localhost:8080/v3/api-docs` para integracao com outras plataformas.
- Agrupamento "Plataforma" cobre todos os recursos sob `/api/**`.

## Seeds e banco de dados

- Arquivo `src/main/resources/data.sql` popula competencias-chave (IA, Ciencia de Dados, Empatia, Colaboracao), trilhas mapeadas e matriculas iniciais.
- Estrutura de tabelas segue modelo sugerido na proposta (usuarios, trilhas, competencias, trilha_competencia, matriculas).

## Conexao com o Futuro do Trabalho

- Trilhas integram tecnologias emergentes (IA, dados) e habilidades humanas (empatia, colaboracao) para 2030.
- Matriculas vinculam profissionais a jornadas alinhadas aos ODS, gerando indicadores de empregabilidade inclusiva.

## Testes

- `mvn test` roda o teste de contexto `UpskillPlatformApplicationTests`.
- Recomenda-se testar endpoints com Postman/Insomnia usando os exemplos acima.
