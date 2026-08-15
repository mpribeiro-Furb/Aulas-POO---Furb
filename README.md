# 📚 POO — Programação Orientada a Objetos | FURB

Repositório de estudos da disciplina de **Programação Orientada a Objetos** da FURB.  
Aqui estão organizados os códigos desenvolvidos em aula, slides, PDFs e materiais de apoio.

---

## 🗂️ Estrutura do Repositório

```
📦 POO-FURB
 ├── 📁 aulas/
 │   ├── 📁 Aula01/
 │   │   ├── 📁 codigo/src/     → Código Java desenvolvido na aula
 │   │   ├── 📁 slides/         → Slides da aula (PDF/PPTX)
 │   │   └── 📁 materiais/      → PDFs, listas e outros materiais
 │   ├── 📁 Aula02/
 │   │   └── ...
 │   └── 📁 Aula03/             ✅ Introdução a Classes e Objetos
 │       ├── 📁 codigo/src/     → Pessoa, Produto, Carro, Livro, Motor, Fabricante
 │       ├── 📁 slides/
 │       └── 📁 materiais/
 │
 └── 📁 recursos/
     ├── 📁 livros/             → Livros e e-books de referência
     ├── 📁 referencias/        → Links, cheat sheets, documentação
     └── 📁 exercicios/         → Exercícios extras e desafios
```

---

## 📖 Conteúdo das Aulas

| Aula | Tema | Conceitos Abordados |
|------|------|---------------------|
| Aula 01 | Introdução à POO | Paradigma OO, histórico, diferenças com programação procedural |
| Aula 02 | Primeiros passos em Java | Sintaxe básica, tipos de dados, estruturas de controle |
| Aula 03 | Classes e Objetos | Declaração de classes, atributos, instanciação, referências entre objetos |

---

## 💻 Aula 03 — Classes e Objetos

### Diagrama de Classes

```
Pessoa              Produto             Carro
──────────          ────────────        ──────────────
nome: String        nome: String        modelo: String
idade: int          preco: double       cor: String
altura: double      comprador: Pessoa   ano: String
                    fabricante:         quilometragem: double
maiorDeIdade()      Fabricante          dono: Pessoa
                    qtdEstoque: int     motor: Motor


Livro               Fabricante          Motor
──────────          ──────────          ──────────────
titulo: String      nome: String        potencia: int
numeroPaginas: int  pais: String        cilindrada: double
anoPubli: String                        combustivel: String
autor: Pessoa
paginaAtual: int
```

### Classes implementadas

- **`Pessoa`** — Atributos pessoais + método `maiorDeIdade()`
- **`Produto`** — Relacionado a `Pessoa` (comprador) e `Fabricante`
- **`Carro`** — Relacionado a `Pessoa` (dono) e `Motor`
- **`Livro`** — Relacionado a `Pessoa` (autor)
- **`Motor`** — Atributos técnicos de um motor
- **`Fabricante`** — Dados do fabricante de um produto
- **`Main`** — Classe principal com exemplos de instanciação e uso

---

## 🛠️ Como usar

### Pré-requisitos
- [Java JDK 17+](https://adoptium.net/)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recomendado)

### Executando o projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/mpribeiro-Furb/POO-FURB.git
   ```

2. Abra o IntelliJ IDEA e vá em `File > Open`, selecione **a pasta `codigo/` da aula desejada**:
   ```
   aulas/Aula03/codigo   ← abra essa pasta, não a raiz do repositório
   ```
   > ⚠️ **Importante:** sempre abra a pasta `codigo/` de cada aula, nunca a raiz do repositório (`POO-FURB/`). Isso garante que os arquivos gerados pelo IntelliJ (`.idea/`, `*.iml`) fiquem dentro da pasta da aula e sejam ignorados pelo `.gitignore`.

3. Execute a classe `Main.java`.

---

## 📌 Recursos Úteis

- [Documentação oficial do Java](https://docs.oracle.com/en/java/javase/)
- [Java Programming - Oracle Tutorials](https://docs.oracle.com/javase/tutorial/)
- [Clean Code - Robert C. Martin](https://www.amazon.com.br/Clean-Code-Handbook-Software-Craftsmanship/dp/0132350882)

---

## 👤 Autor

**mpribeiro** — Estudante de Ciência da Computação @ FURB  
🔗 [GitHub](https://github.com/mpribeiro-Furb)

---

> *"Código limpo é aquele que foi escrito por alguém que se importa."* — Robert C. Martin
