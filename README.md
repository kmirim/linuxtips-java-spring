# LinuxTips Java Spring Boot

Este é um projeto Java Spring Boot criado para demonstrar a estrutura básica de uma aplicação Java.

## 🚀 Extensões do VS Code (Recomendadas)

Para ter todas as funcionalidades Java e Spring Boot no VS Code, instale estas extensões:

### Extensões Principais:
- **Extension Pack for Java** (`vscjava.vscode-java-pack`) - Pacote completo para Java
- **Spring Boot Extension Pack** (`vmware.vscode-boot-dev-pack`) - Ferramentas Spring Boot
- **Maven for Java** (`vscjava.vscode-maven`) - Suporte ao Maven
- **Spring Boot Tools** (`vmware.vscode-spring-boot`) - IntelliSense para Spring Boot

### Como instalar:
1. Abra VS Code
2. Vá em Extensions (`Ctrl+Shift+X`)
3. Procure por "Extension Pack for Java" e instale
4. Procure por "Spring Boot Extension Pack" e instale

## 📋 Como Criar Projeto Spring Boot no VS Code

### Método 1: Spring Initializr (Recomendado)

1. **Abra Command Palette**: `Ctrl+Shift+P`
2. **Digite**: `Spring Initializr: Generate a Maven Project`
3. **Configure o projeto**:
   - **Language**: Java
   - **Group Id**: `linuxtips` (ou `com.linuxtips`)
   - **Artifact Id**: `demo` (nome do projeto)
   - **Spring Boot Version**: Escolha a mais recente
   - **Package**: `linuxtips.demo`
4. **Escolha dependências**:
   - Spring Web (para APIs REST)
   - Spring Boot DevTools (desenvolvimento)
   - Spring Data JPA (banco de dados)
   - Outras conforme necessário
5. **Clique em "Generate"**
6. **Escolha a pasta** onde salvar o projeto
7. **Abra o projeto** no VS Code

### Método 2: Via Web (Spring Initializr)
1. Acesse: https://start.spring.io/
2. Configure as mesmas opções acima
3. Clique em "Generate" para baixar ZIP
4. Extraia e abra no VS Code

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── linuxtips/
│   │       └── demo/
│   │           ├── DemoApplication.java       # Classe principal
│   │           ├── controller/                # Controladores REST
│   │           │   └── HelloController.java
│   │           ├── service/                   # Lógica de negócio
│   │           │   └── ExampleService.java
│   │           └── model/                     # Modelos de dados
│   │               └── ExampleModel.java
│   └── resources/
│       └── application.properties             # Configurações
└── test/
    └── java/
        └── linuxtips/
            └── demo/
                └── DemoApplicationTests.java  # Testes
```

## 📦 Estrutura de Pacotes Java

### Convenção de nomenclatura:
```
domínio-reverso.empresa.projeto.modulo
```

### Exemplos:
```
com.google.maps          # Google Maps
com.microsoft.azure      # Microsoft Azure
linuxtips.demo           # Projeto de estudos LinuxTips
```

### Para projetos de estudo (recomendado):
```
linuxtips.demo           # ✅ Simples e direto
linuxtips.springboot     # Para estudos Spring Boot
linuxtips.api            # Para estudos de API
```

## 🚀 Como executar

### Pré-requisitos:
- Java 17+ instalado
- VS Code com extensões Java

### Executar o projeto:
```bash
# Via Maven wrapper (recomendado)
./mvnw spring-boot:run

# Ou via Maven instalado
mvn spring-boot:run
```

### Acessar aplicação:
- URL: http://localhost:8080
- Health check: http://localhost:8080/health

## 📚 Comandos úteis

### Compilar projeto:
```bash
./mvnw compile
```

### Executar testes:
```bash
./mvnw test
```

### Gerar JAR:
```bash
./mvnw package
```