# 🔗 Encurtador de URLs

## O que é esse projeto?

Sabe quando você tem um link gigante e cheio de caracteres estranhos, tipo:

```
https://www.meusite.com.br/paginas/produtos/categoria/eletronicos/smartphones/modelo-xpto-128gb-preto?ref=campanha&utm_source=email
```

E queria transformar isso em algo curto e fácil de compartilhar, tipo:

```
http://localhost:8081/aB3xK
```

É exatamente isso que esse projeto faz! Ele é um **encurtador de URLs** — um serviço que pega links longos e gera versões curtas e práticas para compartilhar.

> ⚠️ **Importante:** os links encurtados expiram em **1 minuto** após serem criados. Após esse prazo, o link para de funcionar automaticamente.

---

## Como funciona na prática?

1. Você envia o link longo para o sistema.
2. O sistema gera um código curto (entre 5 e 9 letras/números), aleatório e único.
3. Você recebe de volta um link curto pronto para usar.
4. Qualquer pessoa que acessar esse link curto é redirecionada automaticamente para o link original.

---

## Tecnologias usadas

Você não precisa entender o que cada uma faz em detalhes, mas aqui está o que foi usado para construir o projeto:

| Tecnologia | Para que serve neste projeto |
|---|---|
| **Java 21** | A linguagem de programação principal |
| **Spring Boot 4** | O "esqueleto" que facilita a criação da API |
| **MongoDB** | O banco de dados onde os links ficam salvos |
| **Docker** | Facilita subir o banco de dados sem instalação manual |
| **Apache Commons** | Biblioteca auxiliar para gerar os códigos aleatórios |

---

## Pré-requisitos para rodar o projeto

Antes de começar, você vai precisar ter instalado na sua máquina:

- **Java 21** ou superior → [Baixar aqui](https://www.oracle.com/java/technologies/downloads/)
- **Docker** (para subir o banco de dados) → [Baixar aqui](https://www.docker.com/products/docker-desktop/)
- **Maven** (geralmente já vem com o Java ou a IDE) — ou use o `mvnw` que já está na pasta do projeto

---

## Como rodar o projeto

### Passo 1 — Suba o banco de dados

Com o Docker aberto, entre na pasta do projeto e rode:

```bash
cd docker
docker-compose up -d
```

Isso vai iniciar o MongoDB em segundo plano. Você só precisa fazer isso uma vez (ou toda vez que reiniciar o computador).

### Passo 2 — Inicie a aplicação

Na raiz do projeto, rode:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Aguarde aparecer algo como `Started UrlshortenerApplication` no terminal. Isso significa que está funcionando!

A aplicação ficará disponível em: **http://localhost:8081**

---

## Como usar

### Encurtar um link

Faça uma requisição `POST` para `/shorten-url` com o link que você quer encurtar:

**Exemplo com curl (terminal):**
```bash
curl -X POST http://localhost:8081/shorten-url \
  -H "Content-Type: application/json" \
  -d '{"url": "https://www.google.com.br/search?q=encurtador+de+url"}'
```

**Resposta:**
```json
{
  "shortUrl": "http://localhost:8081/aB3xK9"
}
```

### Acessar o link encurtado

Basta abrir o link curto no navegador:

```
http://localhost:8081/aB3xK9
```

Você será redirecionado automaticamente para o link original. Se o link já tiver expirado (mais de 1 minuto), você verá uma mensagem de "não encontrado".

---

## Estrutura do projeto (para curiosos)

```
urlshortener/
├── docker/                  → Configuração para subir o banco de dados
├── src/
│   └── main/
│       ├── controller/      → Recebe as requisições (encurtar e redirecionar)
│       ├── service/         → Lógica de geração do código curto
│       ├── entities/        → Modelo dos dados salvos no banco
│       ├── repository/      → Comunicação com o banco de dados
│       └── dto/             → Formatos de entrada e saída da API
└── pom.xml                  → Lista de dependências do projeto
```

---

## Configurações

As configurações da aplicação ficam no arquivo `src/main/resources/application.properties`:

```properties
server.port=8081              # Porta onde a aplicação vai rodar
spring.mongodb.host=localhost # Endereço do banco de dados
spring.mongodb.port=27017     # Porta do banco
spring.mongodb.database=shortenerdb
spring.mongodb.username=admin
spring.mongodb.password=admin@1234
```

> 💡 Em produção, recomenda-se usar variáveis de ambiente para não expor usuário e senha no código.

---

