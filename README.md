# 🚀 Projeto Java - Princípio ISP (Interface Segregation Principle)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![POO](https://img.shields.io/badge/POO-Principles-blue?style=for-the-badge)
![SOLID](https://img.shields.io/badge/SOLID-ISP-green?style=for-the-badge)

## 📌 Sobre o Projeto

Responde a questão da atividade

1. Com apenas aquela interface gerenciador de clientes, todas as classes como cliente comum e cliente vip eram obrigadas a fazer implementações de métodos que não seriam usados por elas, ou seja seriam apenas métodos
   que nunca seriam usados, isso fere o principio ISP, então fiz uma refatoração do código utilizando o ISP. Então dividi aquela interface que contiam todas os métodos em 4 diferentes interfaces, assim de acordo com
   a classe terá um interface "ideal" para ela

---

# 🧠 Princípio ISP (Interface Segregation Principle)

O **ISP** diz que:

> Uma classe **não deve ser obrigada a implementar métodos que não usa**.

Ou seja, em vez de criar **uma interface gigante**, criamos **interfaces menores e específicas** para cada responsabilidade.

---

# 🏗 Estrutura do Projeto

```
src
│
├── Main.java
│
├── interfaces
│   ├── ICadastroCliente.java
│   ├── INotificador.java
│   ├── IGerenciadorFidelidade.java
│   └── GerenciadoraDeVip.java
│
├── model
│   ├── ClientComum.java
│   └── ClienteVip.java
│
└── service
    ├── ClientComumService.java
    └── ClienteVIPService.java
```

---

# 📂 Explicação das Pastas

## 📦 interfaces

Contém as **interfaces separadas por responsabilidade**, seguindo o princípio ISP.

### ICadastroCliente
Responsável por operações de cadastro de cliente.

Exemplo:
- cadastrar cliente
- buscar cliente

---

### INotificador
Responsável por **enviar notificações**.

Exemplo:

- enviar mensagem
- avisar cliente

---

### IGerenciadorFidelidade
Responsável por **programas de fidelidade e benefícios**.

Exemplo:

- aplicar descontos
- gerenciar vantagens

---

### GerenciadoraDeVip
Interface específica para **clientes VIP**.

---

# 👤 Modelos (model)

Aqui ficam as **entidades do sistema**.

### ClientComum
Representa um **cliente normal** do sistema.

Contém informações como:

- nome
- email

---

### ClienteVip
Representa um **cliente VIP**, que pode ter benefícios extras como:

- descontos
- vantagens exclusivas
- notificações especiais

---

# ⚙ Serviços (service)

Aqui ficam as **regras de negócio do sistema**.

## ClientComumService

Gerencia clientes comuns.

Funções principais:

✔ cadastrar cliente  
✔ buscar cliente  

---

## ClienteVIPService

Gerencia clientes VIP e possui mais funcionalidades:

✔ cadastrar cliente  
✔ buscar cliente  
✔ aplicar desconto VIP  
✔ enviar notificações  

---

# ▶️ Classe Principal

## Main.java

Aqui é onde o sistema é executado.

Exemplo de uso:

```java
ClienteVIPService clienteVIPService = new ClienteVIPService();

clienteVIPService.cadastrarCliente("Ana Silva", "ana@email.com");
clienteVIPService.buscarClientePorEmail("ana@email.com");
clienteVIPService.aplicarDescontoVIP("ana@email.com", 15.0);
clienteVIPService.enviarNotificacao("ana@email.com", "Chegou ai");

ClientComumService clientComumService = new ClientComumService();
clientComumService.cadastrarCliente("Leandro", "leandrinho@gmail.com");
clientComumService.buscarClientePorEmail("leandrinho@gmail.com");
```

---

# 🎯 Objetivo do Projeto

Este projeto demonstra na prática:

✅ Uso de **interfaces bem separadas**  
✅ Aplicação do **Princípio ISP do SOLID**  
✅ Organização em **camadas (model, service, interfaces)**  
✅ Boas práticas em **Java orientado a objetos**

---

# 🛠 Tecnologias Utilizadas

- ☕ **Java**
- 🧠 **Programação Orientada a Objetos (POO)**
- 📐 **Princípios SOLID**
- 💻 **IntelliJ IDEA**

---

# 👨‍💻 Autor

Projeto desenvolvido por:

**Leandro Mogador ++ 🚀**

---

# ⭐ Conclusão

Seguindo o **Interface Segregation Principle**, conseguimos criar um sistema mais:

✔ modular  
✔ organizado  
✔ flexível  
✔ fácil de evoluir  

Interfaces menores deixam o código **mais limpo e profissional**.

---

⭐ Se curtir o projeto, não esquece de dar um **star no repositório!**
