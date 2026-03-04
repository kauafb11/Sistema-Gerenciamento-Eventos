# Sistema de Gerenciamento de Eventos

Este é um sistema simples de gerenciamento de eventos desenvolvido em Java. A aplicação roda via console (CLI) e permite que usuários se cadastrem, criem eventos, participem de atividades e gerenciem suas agendas.

## 📋 Funcionalidades

### 👤 Usuários
* **Cadastro e Login:** Sistema simples de autenticação por nome.
* **Perfil:** Associação de cidade e endereço ao usuário.

### 📅 Eventos
* **Criação de Eventos:** Cadastro com nome, endereço, categoria, data/hora e descrição.
* **Listagem:**
  * Ver todos os eventos.
  * Filtrar por categoria (Festa, Show, Workshop, etc.).
  * Ver eventos próximos (próximas 48 horas).
  * Ver eventos passados (histórico).
* **Participação:**
  * Inscrever-se em eventos.
  * Cancelar participação.
  * Visualizar "Meus Eventos".

### ⚙️ Sistema
* **Categorias Dinâmicas:** Gerenciamento e adição de novas categorias de eventos.
* **Persistência de Dados:** Funcionalidade para salvar e carregar o estado dos eventos em arquivo (`events.data`).
* **Dados de Exemplo:** O sistema inicia com dados pré-carregados para facilitar testes.

## 🚀 Como Executar

### Pré-requisitos
* Java JDK 8 ou superior instalado.

### Compilação
Navegue até a pasta contendo os arquivos fonte (`.java`) e compile o projeto:

```bash
javac *.java
```

### Execução
Após a compilação, execute a classe principal:

```bash
java Main
```

## 📂 Estrutura do Projeto

O projeto segue uma arquitetura simples orientada a objetos:

* **`Main.java`**: Ponto de entrada da aplicação. Gerencia o fluxo de telas (menus), interação com o usuário via console e inicialização do sistema.
* **`SistemaEventos.java`**: Classe "Controller/Service". Centraliza a lógica de negócios, mantém as listas de usuários e eventos, e gerencia a persistência de arquivos.
* **`Evento.java`**: Classe de modelo que representa um evento, contendo seus atributos (data, local, participantes) e métodos auxiliares de verificação de data.
* **`Usuario.java`**: Classe de modelo que representa os usuários do sistema (nome, endereço, cidade).

## 💾 Persistência

O sistema possui uma opção no Menu Principal para **Salvar** e **Carregar** eventos.
* Os dados são exportados para um arquivo legível chamado `events.data` na raiz de execução do projeto.

## 🛠️ Tecnologias Utilizadas

* **Java SE**: Linguagem base.
* **Java Time API (`java.time`)**: Para manipulação precisa de datas e horários (`LocalDateTime`).
* **Java IO**: Para leitura e escrita de arquivos.
* **Java Stream API**: Para filtragem e busca eficiente de eventos.

---

## Exemplo de Uso

1. Ao iniciar, faça login com um usuário de exemplo (ex: "João Silva") ou crie um novo.
2. No menu principal, selecione **1** para ver os eventos disponíveis.
3. Selecione **4** para participar de um evento específico.
4. Selecione **6** para confirmar sua presença na lista "Meus Eventos".
```
