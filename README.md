# Sistema de Agendamento de Horários

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen)
![Java](https://img.shields.io/badge/Java-21-orange)
![H2](https://img.shields.io/badge/Database-H2-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)

Um sistema simples e eficiente para agendamento de horários, desenvolvido com Spring Boot. Permite gerenciar agendamentos de serviços, profissionais e clientes de forma intuitiva.

## 🚀 Funcionalidades

- **Criar Agendamentos**: Registre novos agendamentos com serviço, profissional, cliente e horário.
- **Listar Agendamentos**: Visualize todos os agendamentos de um dia específico.
- **Atualizar Agendamentos**: Modifique detalhes de agendamentos existentes.
- **Excluir Agendamentos**: Remova agendamentos indesejados.
- **Validação de Conflitos**: Impede agendamentos sobrepostos para o mesmo serviço no mesmo horário.
- **Banco de Dados Embutido**: Utiliza H2 para desenvolvimento e testes.

## 🛠️ Tecnologias Utilizadas

- **Backend**: Spring Boot 4.0.5
- **Linguagem**: Java 21
- **Banco de Dados**: H2 (em memória para desenvolvimento)
- **ORM**: JPA com Hibernate
- **Build Tool**: Maven
- **Outros**: Lombok para redução de boilerplate, Spring Data JPA para repositórios

## 📁 Estrutura do Projeto

```
agendador-horarios/
├── src/
│   ├── main/
│   │   ├── java/com/devdog/agendador_horarios/
│   │   │   ├── AgendadorHorariosApplication.java
│   │   │   ├── controller/
│   │   │   │   └── AgendamentoController.java
│   │   │   ├── infrastructure/
│   │   │   │   ├── entity/
│   │   │   │   │   └── AgendamentoEntity.java
│   │   │   │   └── repository/
│   │   │   │       └── AgendamentoRepository.java
│   │   │   └── services/
│   │   │       └── AgendamentoService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   └── test/
│       └── java/com/devdog/agendador_horarios/
│           └── AgendadorHorariosApplicationTests.java
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 🏃‍♂️ Como Executar

### Pré-requisitos
- Java 21 instalado
- Maven (ou use os wrappers `mvnw`/`mvnw.cmd`)

### Passos
1. **Clone o repositório** (se aplicável):
   ```bash
   git clone <url-do-repositorio>
   cd agendador-horarios
   ```

2. **Compile o projeto**:
   ```bash
   mvn clean compile
   ```

3. **Execute os testes**:
   ```bash
   mvn test
   ```

4. **Execute a aplicação**:
   ```bash
   mvn spring-boot:run
   ```

5. **Acesse a aplicação**:
   - API: `http://localhost:8080`
   - Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:agendamentos-db`)

## 📡 Endpoints da API

### Criar Agendamento
- **POST** `/`
- **Body** (JSON):
  ```json
  {
    "servico": "Corte de Cabelo",
    "profissional": "João Silva",
    "cliente": "Maria Oliveira",
    "telefoneCliente": "11987654321",
    "dataHoraAgendamento": "2026-04-10T14:00:00"
  }
  ```

### Listar Agendamentos do Dia
- **GET** `/?date=2026-04-10`
- **Resposta**: Lista de agendamentos do dia.

### Atualizar Agendamento
- **PUT** `/?cliente=Maria%20Oliveira&dataHoraAgendamento=2026-04-10T14:00:00`
- **Body**: Dados atualizados do agendamento.

### Excluir Agendamento
- **DELETE** `/?cliente=Maria%20Oliveira&dataHoraAgendamento=2026-04-10T14:00:00`

## 🧪 Testes

Execute os testes com:
```bash
mvn test
```

O projeto inclui testes básicos de contexto da aplicação.

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)
3. Commit suas mudanças (`git commit -am 'Adiciona nova feature'`)
4. Push para a branch (`git push origin feature/nova-feature`)
5. Abra um Pull Request

## 📝 Licença

Este projeto é licenciado sob a MIT License - veja o arquivo LICENSE para detalhes.

## 📧 Contato

Desenvolvido por [Seu Nome] - devdog@example.com

---

*Projeto desenvolvido como estudo em Spring Boot e JPA.*
