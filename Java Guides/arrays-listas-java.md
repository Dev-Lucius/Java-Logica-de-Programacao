# 📘 SUPER RESUMO: ARRAYS E LISTAS EM JAVA

> **Versão-base:** Java SE 25 — a LTS mais recente (as LTS atuais são 8, 11, 17, 21 e 25). Quando um recurso depende da versão, aparece como **(Java N+)**.
> **Fontes:** Java Language Specification (JLS, cap. 4, 5, 10 e 15) e Java SE 25 API Documentation (`java.util`, `java.lang`). Os links estão na seção **Referências oficiais**, no final.
> **Legenda:** **⚠️ Atenção** = regra importante · **✅ Boa prática** · **💡 Pegadinha** = o que costuma confundir.
> **Imports:** nos exemplos, assuma `import java.util.*;` quando necessário.

### Recursos que dependem da versão do Java

| Recurso | Desde |
| --- | --- |
| `List.sort`, `forEach`, `removeIf`, `replaceAll`, `Arrays.setAll`, Streams | Java 8 |
| `List.of`, `Arrays.compare`, `Arrays.mismatch` | Java 9 |
| `List.copyOf`, `var`, `Collectors.toUnmodifiableList` | Java 10 |
| `Collection.toArray(IntFunction)` (ex.: `toArray(String[]::new)`) | Java 11 |
| `record`, `Stream.toList()` | Java 16 |
| `SequencedCollection`; em `List`: `getFirst`, `getLast`, `addFirst`, `addLast`, `removeFirst`, `removeLast`, `reversed` | Java 21 |

---

# 1. Visão geral

| | **Array** | **List** |
| --- | --- | --- |
| O que é | Estrutura **da linguagem**: bloco de tamanho fixo com elementos do mesmo tipo | **Interface** da Collections Framework: sequência ordenada e indexada |
| Problema que resolve | Guardar uma quantidade **conhecida** de valores com acesso direto e mínimo overhead | Guardar uma quantidade que **varia** durante a execução, com uma API rica (`add`, `remove`, `contains`, `sort`...) |
| Aceita primitivos? | Sim (`int[]`) | Não — só objetos (`List<Integer>`) |

**Ideia central:** *array é o recurso de baixo nível; `List` é a abstração de alto nível.* Na prática, arrays aparecem quando o tamanho é fixo ou quando há muitos primitivos; `List` (quase sempre `ArrayList`) é a escolha padrão para o resto.

📚 [JLS cap. 10 – Arrays](https://docs.oracle.com/javase/specs/jls/se25/html/jls-10.html) · [`List`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html)

---

# 2. Arrays

## 2.1 Conceito

Em Java, **arrays são objetos** (JLS §10): criados dinamicamente, vivem no heap, e a variável guarda uma **referência**. Todos os elementos têm o mesmo tipo (declarado), o índice começa em **0** e o tamanho é definido **na criação e nunca muda**.

⚠️ **Atenção** — `length` é um **campo** (`a.length`), não um método. Não existe `a.length()` nem `a.size()` para arrays.

## 2.2 Declaração e inicialização

```java
int[] notas;                           // declara (a variável ainda é null)
notas = new int[5];                    // cria 5 posições → [0, 0, 0, 0, 0]
int[] primos = {2, 3, 5, 7};           // inicializador — só vale NA declaração
String[] nomes = new String[]{"Ana", "Bia"};  // forma explícita — vale em qualquer lugar
```

**Explicação:** `new int[5]` aloca o array e preenche com o valor padrão do tipo. O inicializador `{...}` deduz o tamanho pela quantidade de elementos.

**Quando usar:** `{...}` para valores conhecidos no código; `new T[n]` quando `n` só é conhecido em tempo de execução.

> **💡 Pegadinha** — `int notas[]` (estilo C) compila, mas **evite**: o padrão em Java é `int[] notas`.

## 2.3 Valores padrão (JLS §4.12.5)

| Tipo do array | Valor padrão dos elementos |
| --- | --- |
| `byte`, `short`, `int`, `long` | `0` (`0L` em `long`) |
| `float`, `double` | `0.0f`, `0.0d` |
| `char` | `'\u0000'` (caractere nulo) |
| `boolean` | `false` |
| Qualquer tipo de referência (`String`, `Aluno`, ...) | `null` |

## 2.4 Acesso, alteração e `length`

```java
int[] v = {10, 20, 30};
v[0] = 99;                       // altera → [99, 20, 30]
System.out.println(v[2]);        // 30
System.out.println(v.length);    // 3 → último índice válido = length - 1
v[3] = 1;                        // ArrayIndexOutOfBoundsException
```

**Explicação:** os índices válidos vão de `0` a `length - 1`. Qualquer outro lança `ArrayIndexOutOfBoundsException` (exceção em **tempo de execução**, o compilador não avisa). Criar array com tamanho negativo (`new int[-1]`) lança `NegativeArraySizeException`.

> **💡 Pegadinha** — o clássico *off-by-one*: `for (int i = 0; i <= v.length; i++)` explode na última volta. O correto é `i < v.length`.

## 2.5 Arrays multidimensionais

Em Java, uma "matriz" é um **array de arrays**.

```java
int[][] matriz = new int[3][4];          // 3 linhas × 4 colunas (retangular)
matriz[1][2] = 7;

int[][] irregular = new int[3][];        // cria só as linhas; cada linha começa null
irregular[0] = new int[]{1};
irregular[1] = new int[]{1, 2, 3};
irregular[2] = new int[0];
System.out.println(Arrays.deepToString(irregular));  // [[1], [1, 2, 3], []]
```

**Quando usar:** tabelas, tabuleiros, imagens. Linhas podem ter tamanhos diferentes (*jagged array*).

⚠️ **Atenção** — use `Arrays.deepToString`/`deepEquals` em arrays de arrays. `Arrays.toString` imprimiria os endereços das linhas.

## 2.6 Arrays de objetos

```java
record Aluno(String nome, double nota) {}      // record: Java 16+

Aluno[] turma = new Aluno[3];                  // [null, null, null] — NENHUM Aluno foi criado
turma[0] = new Aluno("Ana", 9.5);
System.out.println(turma[1].nome());           // NullPointerException
```

**Explicação:** `new Aluno[3]` cria **3 referências vazias**, não 3 alunos. Cada posição precisa receber um objeto.

> **💡 Pegadinha (covariância)** — arrays são **covariantes**: `String[]` pode ser atribuído a `Object[]`, e o erro só aparece na execução:
> ```java
> Object[] objs = new String[2];
> objs[0] = 42;   // compila, mas lança ArrayStoreException (JLS §10.5)
> ```
> Por isso também não se pode criar arrays de tipos genéricos (`new List<String>[3]` não compila, JLS §15.10.1).

📚 [JLS cap. 10](https://docs.oracle.com/javase/specs/jls/se25/html/jls-10.html) · [JLS §4.12.5](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.12.5)

---

# 3. Operações fundamentais com Arrays

Tudo está em `java.util.Arrays` (classe utilitária com métodos `static`).

## 3.1 Percorrer

```java
int[] a = {5, 3, 8, 1};
for (int i = 0; i < a.length; i++) System.out.println(a[i]);   // for clássico
for (int x : a) System.out.println(x);                         // enhanced for
```

**Quando usar:** `for` clássico quando precisa do **índice** ou vai **alterar** posições; *enhanced for* quando só **lê** os elementos.

> **💡 Pegadinha** — no *enhanced for* a variável é uma **cópia**: `for (int x : a) x *= 2;` **não altera** o array.

## 3.2 Métodos essenciais de `Arrays`

| Método | Para quê | Detalhe que importa |
| --- | --- | --- |
| `Arrays.toString(a)` | Converter para `String` legível: `[5, 3, 8, 1]` | `System.out.println(a)` imprime algo como `[I@1b6d3586` |
| `Arrays.deepToString(a)` | Idem, para arrays multidimensionais | |
| `Arrays.sort(a)` | Ordenar **in place** (altera o próprio array) | Aceita faixa: `sort(a, from, to)` e `Comparator` (só para arrays de objetos) |
| `Arrays.binarySearch(a, chave)` | Busca binária, O(log n) | **Exige array ordenado**; resultado indefinido caso contrário |
| `Arrays.copyOf(a, novoTam)` | Copiar/redimensionar | Trunca se menor; completa com valor padrão (`0`, `null`...) se maior |
| `Arrays.copyOfRange(a, de, ate)` | Copiar um trecho | `ate` é **exclusivo** |
| `Arrays.fill(a, valor)` | Preencher tudo com um valor | Em array de objetos, **todas** as posições apontam para o mesmo objeto |
| `Arrays.equals(a, b)` | Comparar **conteúdo** | `a.equals(b)` compara **identidade** (referência)! |
| `Arrays.deepEquals(a, b)` | Comparar conteúdo de arrays aninhados | |
| `Arrays.asList(arr)` | Visualizar array como `List` | Tamanho fixo — veja seção 12 |
| `Arrays.stream(a)` | Ligar o array a Streams | `int[]` → `IntStream` |
| `Arrays.setAll(a, i -> ...)` | Preencher via função do índice | Java 8+ |
| `Arrays.compare` / `Arrays.mismatch` | Comparar lexicograficamente / achar 1º índice diferente | Java 9+ |

## 3.3 Exemplos

```java
int[] a = {5, 3, 8, 1};

int[] c1 = Arrays.copyOf(a, 6);           // [5, 3, 8, 1, 0, 0]
int[] c2 = Arrays.copyOf(a, 2);           // [5, 3]
int[] c3 = Arrays.copyOfRange(a, 1, 3);   // [3, 8]
int[] c4 = a.clone();                     // cópia rasa de um array simples

Arrays.sort(a);                           // a = [1, 3, 5, 8]
int pos = Arrays.binarySearch(a, 5);      // 2
int ins = Arrays.binarySearch(a, 4);      // -3  →  -(ponto de inserção 2) - 1

int[] z = new int[4];
Arrays.fill(z, -1);                       // [-1, -1, -1, -1]

System.out.println(Arrays.equals(a, new int[]{1, 3, 5, 8}));  // true
System.out.println(Arrays.toString(a));                       // [1, 3, 5, 8]
```

**Explicação:** `binarySearch` devolve o índice se achar; se não achar, devolve `-(ponto de inserção) - 1` — um número **negativo** que também diz onde o valor entraria.

⚠️ **Atenção** — `int[] b = a;` **não copia**: as duas variáveis apontam para o **mesmo** array. Para copiar use `copyOf`, `copyOfRange`, `clone()` ou `System.arraycopy`.

## 3.4 Ordenação decrescente e ordenação de objetos

```java
Integer[] caixas = {5, 3, 8};                       // precisa ser Integer[], não int[]
Arrays.sort(caixas, Comparator.reverseOrder());     // [8, 5, 3]

Aluno[] turma = {new Aluno("Caio", 7), new Aluno("Ana", 9)};
Arrays.sort(turma, Comparator.comparing(Aluno::nome));
```

> **💡 Pegadinha** — `Arrays.sort(int[], Comparator)` **não existe**: `Comparator` só funciona com arrays de **objetos**. Para ordenar `int[]` em ordem decrescente: ordene e inverta, ou use `Integer[]`.

**Sobre estabilidade:** para arrays de objetos a ordenação é **estável** (elementos iguais mantêm a ordem original). Para primitivos a estabilidade é irrelevante.

📚 [`Arrays`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Arrays.html)

---

# 4. List e Collections Framework

## 4.1 A hierarquia

```text
Iterable<E>                 (java.lang)  → habilita o for-each
   ↓
Collection<E>               (java.util)  → add, remove, contains, size, stream...
   ↓
SequencedCollection<E>      (Java 21+)   → getFirst, getLast, reversed...
   ↓
List<E>                     → ordem + acesso por índice + duplicatas
   ├── ArrayList<E>
   ├── LinkedList<E>        (também implementa Deque<E>)
   ├── Vector<E> ← Stack<E> (legados — evite em código novo)
   └── CopyOnWriteArrayList<E>   (java.util.concurrent)
```

⚠️ **Atenção (diferença entre versões)** — antes do Java 21, `List` estendia `Collection` diretamente. A partir do Java 21, `List` estende `SequencedCollection`, que por sua vez estende `Collection`. Para uso do dia a dia, a cadeia `Iterable → Collection → List` continua válida.

## 4.2 `Map` fica de fora

```text
Map<K,V>      ← NÃO estende Collection nem Iterable
```

`Map` guarda pares chave→valor e faz parte da Collections Framework, mas **não** da hierarquia `Collection`. Ele oferece *visões* que são `Collection`: `keySet()` (um `Set`), `values()` (uma `Collection`) e `entrySet()`. `Set` e `Queue` são "irmãos" de `List`, também sob `Collection`.

## 4.3 Interface × implementação

- **Interface** (`List`) = **contrato**: *o que* pode ser feito.
- **Implementação** (`ArrayList`, `LinkedList`) = **como** é feito (estrutura interna, custos).

```java
List<String> nomes = new ArrayList<>();   // tipo da variável = contrato; objeto = implementação
```

**Quando usar:** declare a variável pela **interface**; escolha a implementação **só no `new`**. Assim, trocar `ArrayList` por outra implementação mexe numa única linha.

> **💡 Pegadinha** — `List` é **interface**: `new List<String>()` não compila. Métodos exclusivos da implementação (`ensureCapacity`, `trimToSize` do `ArrayList`) exigem declarar a variável como `ArrayList`.

📚 [`Collection`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collection.html) · [`SequencedCollection`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/SequencedCollection.html) · [`Iterable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Iterable.html)

---

# 5. ArrayList

## 5.1 Características

- Implementação de `List` baseada em **array redimensionável** ("Resizable-array implementation").
- Permite **duplicatas** e **`null`**; mantém a **ordem de inserção**.
- Acesso por índice em tempo constante; implementa `RandomAccess` (marcador que indica acesso posicional rápido).
- **Não é thread-safe** (não sincronizada).

## 5.2 Funcionamento conceitual e crescimento

```text
size = 3, capacidade = 10
índice:  0      1      2      3 ...  9
       ["Ana", "Bia", "Caio",  _  ...  _ ]
```

- **`size`** = quantos elementos existem. **Capacidade** = tamanho do array interno. São coisas diferentes.
- Quando `size` alcança a capacidade e você faz `add`, o `ArrayList` cria um array **maior**, copia tudo e descarta o antigo.
- A documentação garante que `add` tem **custo constante amortizado**, mas **não especifica** a política de crescimento. O construtor padrão tem capacidade inicial documentada de **dez**. (Detalhe de implementação do OpenJDK, não garantido: o array cresce em torno de 1,5×.)
- Se você sabe o tamanho aproximado: `new ArrayList<>(10_000)` evita cópias. Também existem `ensureCapacity(n)` e `trimToSize()`.

## 5.3 Operações principais

```java
List<String> nomes = new ArrayList<>();
nomes.add("Ana");                         // [Ana]
nomes.add("Carlos");                      // [Ana, Carlos]
nomes.add(1, "Bia");                      // [Ana, Bia, Carlos]  (desloca à direita)
String primeiro = nomes.get(0);           // "Ana"
nomes.set(2, "Caio");                     // [Ana, Bia, Caio]    (devolve o antigo: "Carlos")
nomes.remove("Bia");                      // remove por OBJETO → true      → [Ana, Caio]
nomes.remove(0);                          // remove por ÍNDICE → "Ana"     → [Caio]
boolean tem = nomes.contains("Caio");     // true   (usa equals)
int idx = nomes.indexOf("Caio");          // 0      (-1 se não achar)
int n = nomes.size();                     // 1
boolean vazia = nomes.isEmpty();          // false
nomes.addAll(List.of("Duda", "Edu"));     // [Caio, Duda, Edu]
nomes.removeIf(s -> s.startsWith("D"));   // [Caio, Edu]
nomes.clear();                            // []
```

| Método | O que faz | Custo típico |
| --- | --- | --- |
| `add(e)` | Insere no fim | O(1) amortizado |
| `add(i, e)` | Insere na posição `i`, deslocando o restante | O(n) |
| `get(i)` / `set(i, e)` | Lê / substitui na posição `i` | O(1) |
| `remove(i)` / `remove(obj)` | Remove e desloca o restante à esquerda | O(n) (O(1) se for o último) |
| `contains` / `indexOf` | Busca linear usando `equals` | O(n) |
| `size` / `isEmpty` | Tamanho / vazio? | O(1) |
| `clear` | Esvazia | O(n) |
| `addAll(coll)` | Anexa vários elementos | O(k), k = tamanho de `coll` |
| `removeIf(pred)` | Remove todos que satisfazem o predicado | O(n) |
| `replaceAll(op)` | Aplica função a cada elemento | O(n) |

⚠️ **Atenção** — `get(i)`, `set(i, e)` e `remove(i)` lançam `IndexOutOfBoundsException` se `i < 0 || i >= size()`. `add(i, e)` aceita `i == size()` (equivale a anexar).

## 5.4 Por que `ArrayList` é a escolha padrão

1. Acesso por índice O(1) e `add` no fim O(1) amortizado — os padrões mais comuns.
2. Elementos ficam em um **array contíguo de referências**: percorrer é rápido (boa localidade de cache).
3. Baixo overhead de memória (uma referência por elemento, sem objeto-nó).
4. A própria documentação diz que o fator constante é baixo comparado ao do `LinkedList`.

**Quando NÃO é ideal:** muitas inserções/remoções no **início**, ou como fila/pilha pura (para isso, `ArrayDeque`).

> **💡 Pegadinha** — `new ArrayList<>(10)` cria uma lista de **capacidade 10 e tamanho 0**. `lista.set(5, "x")` lança `IndexOutOfBoundsException`.

📚 [`ArrayList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html) · [`RandomAccess`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/RandomAccess.html)

---

# 6. LinkedList

## 6.1 Funcionamento conceitual

É uma **lista duplamente encadeada**: cada elemento fica em um **nó** com três campos — o item, uma referência ao nó anterior e uma ao próximo. Implementa `List` **e** `Deque`; permite `null`.

```text
null ← [prev | "A" | next] ⇄ [prev | "B" | next] ⇄ [prev | "C" | next] → null
           first                                          last
```

## 6.2 Acesso, inserção e remoção

```java
LinkedList<String> l = new LinkedList<>();
l.addFirst("B");           // [B]
l.addLast("C");            // [B, C]
l.addFirst("A");           // [A, B, C]      → pontas: O(1)
l.removeFirst();           // "A"            → pontas: O(1)
l.peekFirst();             // "B" (null se vazia)
l.get(1);                  // "C"            → O(n): percorre os nós
```

**Explicação:** a documentação diz que operações com índice **percorrem a lista a partir do início ou do fim, o que estiver mais próximo**. Não há acesso direto.

| Operação | Custo no `LinkedList` | Observação |
| --- | --- | --- |
| `get(i)`, `set(i, e)` | O(n) | Percorre até o nó |
| `addFirst`, `addLast`, `removeFirst`, `removeLast` | O(1) | Pontas |
| `add(i, e)`, `remove(i)` | O(n) | **Achar** a posição custa O(n); só *religar* os nós é O(1) |
| `contains`, `indexOf` | O(n) | Busca linear |
| Inserir/remover via `ListIterator` já posicionado | O(1) por operação | O iterador já está no nó |

## 6.3 O mito: "LinkedList é sempre melhor para inserção e remoção"

Essa frase confunde **religar nós** com **chegar até o nó**.

- Em `lista.add(5000, x)`, o `LinkedList` gasta O(n) **percorrendo** 5000 nós (saltos de ponteiro, com muitos *cache misses*). O `ArrayList` gasta O(n) **deslocando** elementos, mas faz isso com uma cópia de bloco de memória, muito rápida em hardware real.
- Cada elemento do `LinkedList` exige um **objeto-nó extra** (mais memória e mais trabalho para o coletor de lixo).
- Resultado: em muitos cenários práticos o `ArrayList` ganha **mesmo no meio da lista**.

**Quando o `LinkedList` pode fazer sentido:**

1. Você percorre uma lista **grande** com `ListIterator` e faz **muitas inserções/remoções no ponto onde o iterador está** (a única situação em que a vantagem teórica se realiza).
2. Você realmente precisa de **`List` e `Deque` ao mesmo tempo** no mesmo objeto (raro).

**Como fila ou pilha:** prefira `ArrayDeque`. A documentação do `ArrayDeque` afirma que ele provavelmente é mais rápido que `LinkedList` como fila e mais rápido que `Stack` como pilha.

```java
ListIterator<String> it = lista.listIterator();
while (it.hasNext()) {
    if (it.next().equals("B")) it.add("B2");   // insere logo após "B", sem reposicionar
}
```

⚠️ **Atenção** — `for (int i = 0; i < l.size(); i++) l.get(i)` em um `LinkedList` é **O(n²)**. Use *for-each* ou iterador. A documentação de `List` já recomenda iterar em vez de indexar quando não se conhece a implementação.

📚 [`LinkedList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html) · [`ArrayDeque`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayDeque.html)

---

# 7. Comparação: Array × ArrayList × LinkedList

| Característica | Array | ArrayList | LinkedList |
| --- | --- | --- | --- |
| **Tamanho** | Fixo, definido na criação | Dinâmico (redimensiona o array interno) | Dinâmico (um nó por elemento) |
| **Tipos primitivos** | **Sim** (`int[]`) | **Não** — só referências (`Integer` via autoboxing) | **Não** — idem |
| **Generics** | Sem suporte seguro (arrays são covariantes e *reificados*; `new List<String>[n]` é proibido) | **Sim** (`ArrayList<String>`) | **Sim** |
| **Acesso por índice** | O(1) | O(1) | O(n) |
| **Inserção** | Não existe "inserir": é preciso criar outro array ou deslocar manualmente (O(n)) | Fim: O(1) amortizado · Início/meio: O(n) | Pontas: O(1) · Meio: O(n) para achar (+ O(1) para religar) |
| **Remoção** | Idem: deslocar/recriar (O(n)) | Fim: O(1) · Início/meio: O(n) | Pontas: O(1) · Meio: O(n) para achar (+ O(1) para religar) |
| **Memória** | Mínima; primitivos ficam "crus" | Array interno de referências (pode ter capacidade sobrando) + objetos `Integer` se boxing | A maior: objeto-nó (item + prev + next) por elemento + boxing |
| **Flexibilidade** | Baixa: só `length` e indexação (utilidades em `Arrays`) | Alta: API completa de `List` | Alta: API de `List` **e** `Deque` |
| **Caso de uso típico** | Tamanho conhecido, matrizes, muitos primitivos, código de baixo nível, `String[] args` | **Padrão** para sequências que mudam | Raro: edições via iterador em lista grande; uso como `Deque` (embora `ArrayDeque` costume ser melhor) |

> **⚠️ Atenção** — a tabela mostra **ordem de grandeza**. Desempenho real depende de cache, boxing, coletor de lixo e do tamanho dos dados (seção 15).

## Como decidir (raciocínio prático)

1. **Tamanho fixo e conhecido, ou muito dado primitivo?** → array.
2. **Coleção que cresce/encolhe?** → `ArrayList` (`List<T> x = new ArrayList<>()`).
3. **Não vai mudar depois de criada?** → `List.of(...)` / `List.copyOf(...)`.
4. **Fila ou pilha?** → `ArrayDeque`.
5. **Muitas edições no meio via iterador numa lista grande, e medido?** → considere `LinkedList`.

✅ **Boa prática** — comece com `ArrayList`. Só troque de estrutura com um motivo concreto (e, de preferência, medido).

---
# 8. Arrays × Listas

```java
int[] numeros = new int[5];                   // 5 valores int guardados diretamente

List<Integer> numeros2 = new ArrayList<>();   // referências a objetos Integer
```

## 8.1 Por que `List<Integer>` não guarda `int`

Generics funcionam **só com tipos de referência**. `List<int>` **não compila**. Por isso a lista guarda objetos `Integer`, e o compilador converte automaticamente:

```java
List<Integer> l = new ArrayList<>();
l.add(10);            // autoboxing: o compilador faz l.add(Integer.valueOf(10))
int x = l.get(0);     // unboxing:   o compilador faz l.get(0).intValue()
```

- **Autoboxing** = converter `int` → `Integer` automaticamente (JLS §5.1.7).
- **Unboxing** = converter `Integer` → `int` automaticamente (JLS §5.1.8).

**Quando usar o quê:** `int[]` para grandes volumes numéricos (sem objetos extras); `List<Integer>` quando você precisa da API de `List` ou do tamanho variável.

## 8.2 Armadilhas do boxing

```java
Integer a = 127, b = 127;
System.out.println(a == b);        // true  (cache de valores pequenos)
Integer c = 128, d = 128;
System.out.println(c == d);        // false (objetos diferentes!)
System.out.println(c.equals(d));   // true

List<Integer> l = new ArrayList<>();
l.add(null);
int x = l.get(0);                  // NullPointerException (unboxing de null)
```

> **💡 Pegadinha** — `Integer.valueOf` mantém em cache os valores de **-128 a 127**; fora dessa faixa, `==` compara referências. **Para objetos, compare sempre com `equals`.**

> ⚠️ **Atenção** — cada `Integer` é um objeto: `List<Integer>` com milhões de elementos usa bem mais memória que `int[]` e é mais lenta de percorrer.

📚 [`Integer`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Integer.html) · [JLS §5.1.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.7)

---

# 9. Generics

**O que é:** a parte `<T>` indica **qual tipo de elemento** a lista guarda. O compilador usa isso para **impedir tipos errados** e **dispensar casts**.

```java
List<String>  nomes    = new ArrayList<>();   // só String
List<Integer> idades   = new ArrayList<>();   // só Integer
List<Usuario> usuarios = new ArrayList<>();   // só Usuario (ou subclasses)

nomes.add("Ana");
nomes.add(42);                  // ERRO DE COMPILAÇÃO
String s = nomes.get(0);        // sem cast
```

## 9.1 Por que evitar *raw types*

```java
List lista = new ArrayList();       // raw type: sem generics
lista.add("Ana");
lista.add(42);                      // compila (só avisa)
String s = (String) lista.get(1);   // ClassCastException só na EXECUÇÃO
```

Com generics o erro aparece **ao compilar**; sem generics, **em produção**.

✅ **Boa prática** — nunca use *raw types* quando generics são possíveis.

## 9.2 Três detalhes que caem em prova

- **Diamante `<>`:** `new ArrayList<>()` — o compilador deduz o tipo do lado esquerdo.
- **Invariância:** `List<String>` **não é** `List<Object>`, mesmo `String` sendo `Object`:
  ```java
  List<Object> o = new ArrayList<String>();           // ERRO de compilação
  List<? extends Number> leitura = new ArrayList<Integer>();  // OK para LER; não dá para adicionar
  ```
  (Arrays são covariantes; *generics* são invariantes — por isso um erro é detectado em execução e o outro na compilação.)
- **Só referências:** `List<int>` não existe; use `List<Integer>`.

> 💡 **Pegadinha** — em tempo de execução os tipos genéricos são apagados (*type erasure*): a JVM enxerga apenas `List`. Daí vêm restrições como `new T[]` e `new List<String>[3]`.

---

# 10. Percorrendo Lists

```java
List<String> nomes = new ArrayList<>(List.of("Ana", "Bia", "Caio"));
```

| Forma | Exemplo | Quando faz sentido |
| --- | --- | --- |
| `for` com índice | `for (int i = 0; i < nomes.size(); i++) nomes.get(i)` | Precisa do **índice**; lista de acesso rápido (`ArrayList`) |
| *enhanced for* | `for (String n : nomes) System.out.println(n);` | **Leitura simples**; funciona bem em qualquer `List` |
| `Iterator` | `Iterator<String> it = nomes.iterator();` | **Remover** durante a travessia com segurança |
| `ListIterator` | `nomes.listIterator()` | Ir e voltar, **substituir** (`set`) ou **inserir** (`add`) durante a travessia |
| `forEach` | `nomes.forEach(System.out::println);` | Aplicar uma ação em cada elemento, código curto |
| *Stream* | `nomes.stream().filter(...).map(...).toList()` | **Transformar, filtrar, agregar** (só quando isso é o objetivo) |

```java
// Iterator: remoção segura
Iterator<String> it = nomes.iterator();
while (it.hasNext()) {
    if (it.next().startsWith("B")) it.remove();     // [Ana, Caio]
}

// ListIterator: alterar e andar para trás
ListIterator<String> li = nomes.listIterator();
while (li.hasNext()) li.set(li.next().toUpperCase());     // [ANA, CAIO]
while (li.hasPrevious()) System.out.println(li.previous());   // CAIO, ANA

// forEach com method reference
nomes.forEach(System.out::println);

// Stream: quando há transformação
List<String> longos = nomes.stream()
        .filter(n -> n.length() > 3)
        .map(String::toLowerCase)
        .toList();                                    // toList(): Java 16+

// Ordem inversa (Java 21+): visão invertida, sem copiar
for (String n : nomes.reversed()) System.out.println(n);
```

**Explicação:** `it.next()` avança e devolve o elemento; `it.remove()` apaga o **último** devolvido por `next()`. `ListIterator` acrescenta `hasPrevious/previous`, `set`, `add`, `nextIndex`, `previousIndex`.

⚠️ **Atenção** — **não** chame `lista.remove(...)` ou `lista.add(...)` dentro de um *for-each* sobre a mesma lista: causa `ConcurrentModificationException` (seção 17). Use `Iterator.remove()` ou `removeIf`.

✅ **Boa prática** — *for-each* por padrão; `for` com índice só se precisar do índice; `removeIf` para filtrar a própria lista; *Stream* para transformar, **não** para qualquer laço simples.

📚 [`Iterator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Iterator.html) · [`ListIterator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ListIterator.html)

---

# 11. Collections

`java.util.Collections` é uma classe utilitária com métodos `static` que operam sobre **coleções** (principalmente `List`).

```java
List<Integer> n = new ArrayList<>(List.of(5, 3, 8, 3, 1));

Collections.sort(n);                     // [1, 3, 3, 5, 8]  (in place, estável)
Collections.reverse(n);                  // [8, 5, 3, 3, 1]
Collections.shuffle(n);                  // ordem aleatória (aceita um Random para reprodutibilidade)
int menor = Collections.min(n);          // 1
int maior = Collections.max(n);          // 8
int qtd   = Collections.frequency(n, 3); // 2
Collections.sort(n);
int pos = Collections.binarySearch(n, 5);// 3   → lista PRECISA estar ordenada

List<Integer> leitura = Collections.unmodifiableList(n);   // visão somente leitura
```

| Método | O que faz | Observação |
| --- | --- | --- |
| `sort(list)` / `sort(list, cmp)` | Ordena a lista | Elementos devem ser `Comparable` (ou use `Comparator`); equivale a `list.sort(null)` |
| `reverse(list)` | Inverte a ordem | |
| `shuffle(list)` | Embaralha | `shuffle(list, new Random(42))` = resultado repetível |
| `min` / `max` | Menor / maior | Lança `NoSuchElementException` se a coleção estiver vazia |
| `frequency(c, o)` | Conta ocorrências (via `equals`) | |
| `binarySearch(list, chave)` | Busca binária | **Lista ordenada**; devolve `-(ponto de inserção) - 1` se não achar; O(log n) em listas de acesso aleatório |
| `unmodifiableList(list)` | **Visão** não modificável | Reflete mudanças na lista original (seção 13) |
| `swap(list, i, j)` | Troca dois elementos | |
| `nCopies(n, obj)` | Lista imutável com `n` referências ao **mesmo** objeto | |
| `emptyList()` | Lista vazia imutável | Alternativa: `List.of()` |

## `Collections` × `Arrays` × `Collection`

| | Opera sobre | Exemplos |
| --- | --- | --- |
| `Arrays` | **Arrays** (`int[]`, `String[]`...) | `Arrays.sort(a)`, `Arrays.toString(a)`, `Arrays.copyOf(a, n)` |
| `Collections` | **Coleções** (`List`, `Set`...) | `Collections.sort(l)`, `Collections.max(l)` |
| `Collection` (sem "s") | É uma **interface** (a raiz de `List`, `Set`, `Queue`) | `Collection<String> c = new ArrayList<>();` |

> 💡 **Pegadinha** — `Collection` (interface) ≠ `Collections` (classe utilitária). E `Collections.sort(array)` **não existe**: para arrays é `Arrays.sort`.

📚 [`Collections`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collections.html)

---

# 12. Conversão entre Arrays e Lists

## 12.1 Array → List

```java
String[] arr = {"a", "b", "c"};

// 1) Arrays.asList: VISÃO de tamanho fixo, ligada ao array
List<String> view = Arrays.asList(arr);
view.set(0, "X");        // OK → arr passa a ser {"X", "b", "c"}
arr[1] = "Y";            // reflete na lista → [X, Y, c]
view.add("d");           // UnsupportedOperationException
view.remove(0);          // UnsupportedOperationException

// 2) Lista modificável e independente (cópia)
List<String> mutavel = new ArrayList<>(Arrays.asList(arr));

// 3) Lista não modificável e independente (Java 9+)
List<String> fixa = List.of(arr);        // (o array é aceito como varargs)
```

⚠️ **Atenção** — `Arrays.asList` devolve uma lista **de tamanho fixo, "write-through"** com o array: `set` é permitido, `add`/`remove` não (`UnsupportedOperationException`). Isso surpreende porque `Arrays.asList` **não** devolve o `java.util.ArrayList` que você conhece.

> 💡 **Pegadinha (primitivos)** — `Arrays.asList(int[])` **não** gera `List<Integer>`:
> ```java
> int[] nums = {3, 1, 2};
> List<int[]> errado = Arrays.asList(nums);   // 1 único elemento: o próprio array!
> ```
> Para `int[]` → `List<Integer>`: `Arrays.stream(nums).boxed().toList()` (não modificável, Java 16+) ou `new ArrayList<>(Arrays.stream(nums).boxed().toList())` (modificável).

## 12.2 List → array

```java
List<String> lista = List.of("a", "b");

String[] a1 = lista.toArray(new String[0]);   // forma clássica da documentação
String[] a2 = lista.toArray(String[]::new);   // Java 11+: mais clara
Object[] o  = lista.toArray();                // devolve Object[]
String[] x  = (String[]) lista.toArray();     // ClassCastException!

// List<Integer> → int[]
int[] vetor = List.of(3, 1, 2).stream().mapToInt(Integer::intValue).toArray();
```

**Explicação:** `toArray()` sem argumentos devolve `Object[]`, e esse array não pode ser convertido por cast para `String[]`. O array devolvido é **uma cópia** ("seguro": a lista não guarda referência a ele).

## 12.3 `Arrays.asList` × `List.of` × `new ArrayList<>`

| | `Arrays.asList(...)` | `List.of(...)` (Java 9+) | `new ArrayList<>(...)` |
| --- | --- | --- | --- |
| Tamanho | Fixo | Fixo | Variável |
| `set` | ✅ | ❌ `UnsupportedOperationException` | ✅ |
| `add` / `remove` | ❌ `UnsupportedOperationException` | ❌ `UnsupportedOperationException` | ✅ |
| Aceita `null` | ✅ | ❌ `NullPointerException` | ✅ |
| Ligada ao array de origem? | **Sim** (visão, *write-through*) | Não (independente) | Não (cópia) |
| Quem é modificável? | Só elementos (`set`) | Nada | Tudo |

📚 [`Arrays.asList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Arrays.html#asList(T...)) · [`List.toArray`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#toArray(T%5B%5D)) · [`List.of`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#of(E...))

---

# 13. Imutabilidade e listas não modificáveis

## 13.1 As ferramentas

| Ferramenta | O que é | Aceita `null`? | Reflete mudanças na lista original? |
| --- | --- | --- | --- |
| `List.of(...)` (9+) | Lista **não modificável**, criada do zero | ❌ NPE | — (não há "original") |
| `List.copyOf(coll)` (10+) | **Cópia** não modificável de uma coleção | ❌ NPE | ❌ Não |
| `Collections.unmodifiableList(l)` | **Visão** não modificável de `l` | ✅ (se `l` aceitar) | ✅ **Sim** |
| `Stream.toList()` (16+) | Lista não modificável a partir de um Stream | ✅ | ❌ Não |

## 13.2 Cópia × visão

```java
List<String> original = new ArrayList<>(List.of("a", "b"));
List<String> visao = Collections.unmodifiableList(original);   // VISÃO
List<String> copia = List.copyOf(original);                    // CÓPIA

original.add("c");
System.out.println(visao);   // [a, b, c]  ← acompanha a original
System.out.println(copia);   // [a, b]     ← independente
visao.add("x");              // UnsupportedOperationException
```

**Explicação:** a visão só **impede você de modificar por ela**; quem tem a lista original continua podendo alterá-la, e a visão mostra tudo. A cópia é um objeto separado.

## 13.3 "Não modificável" ≠ "imutável"

- **Não modificável:** não dá para adicionar, remover ou substituir elementos **por essa lista**.
- **Imutável:** nada muda **nunca**. Uma lista não modificável só é imutável se os **elementos** também forem imutáveis (a própria documentação de `List` faz essa ressalva).

```java
List<StringBuilder> l = List.of(new StringBuilder("x"));
l.get(0).append("!");        // permitido: a lista "parece" ter mudado → ["x!"]
```

> 💡 **Pegadinha** — `List.of(...)` impede `add/remove/set`, mas **não** impede alterar os objetos que estão dentro. Use elementos imutáveis (`String`, `record` com campos imutáveis, `LocalDate`...) quando quiser imutabilidade de verdade.

## 13.4 Cópia defensiva

**Problema:** guardar a lista recebida (ou devolver a lista interna) deixa o código externo mexer no seu estado.

```java
public class Turma {
    private final List<String> alunos;

    public Turma(List<String> alunos) {
        this.alunos = List.copyOf(alunos);       // copia na ENTRADA (quem passou não afeta a Turma)
    }

    public List<String> getAlunos() {
        return alunos;                           // já é não modificável: seguro devolver
    }
}
```

Se a classe precisa **alterar** a própria lista, guarde uma cópia modificável e exponha uma visão ou cópia:

```java
private final List<String> alunos = new ArrayList<>();
public void matricular(String nome) { alunos.add(nome); }
public List<String> getAlunos() { return Collections.unmodifiableList(alunos); }  // visão
// ou: return List.copyOf(alunos);   // cópia (um "retrato" do momento)
```

✅ **Boa prática** — copie na entrada, proteja na saída. `List.copyOf` rejeita `null` (NPE): isso é uma vantagem para detectar erros cedo, mas atenção a dados que possam conter `null`.

📚 [Seção "Unmodifiable Lists" da `List`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#unmodifiable)

---

# 14. Ordenação

## 14.1 As quatro ferramentas

| Ferramenta | Aplica-se a | Observações |
| --- | --- | --- |
| `Arrays.sort(a)` | Arrays (primitivos e objetos) | Ordena **in place**. Em arrays de objetos é **estável** |
| `Collections.sort(list)` | `List` de elementos `Comparable` | Ordem natural; delega a `list.sort(null)` |
| `list.sort(cmp)` | `List` | **Forma preferida** (Java 8+): aceita `Comparator` ou `null` (= ordem natural); **estável**; exige lista modificável |
| `stream.sorted(...)` | Qualquer Stream | **Não altera** a origem; devolve nova sequência |

## 14.2 `Comparable` × `Comparator`

| | `Comparable<T>` | `Comparator<T>` |
| --- | --- | --- |
| Onde fica | **Dentro** da classe dos elementos | **Fora**, é um objeto separado |
| Método | `int compareTo(T outro)` | `int compare(T a, T b)` |
| Quantos por classe | **Um** (a ordem "natural") | **Quantos quiser** |
| Quando usar | Existe uma ordem óbvia (nome, data...) | Várias ordens possíveis, ou você não pode alterar a classe |

```java
record Aluno(String nome, double nota) implements Comparable<Aluno> {
    @Override
    public int compareTo(Aluno outro) {            // ordem natural: por nome
        return nome.compareTo(outro.nome);
    }
}

List<Aluno> alunos = new ArrayList<>(List.of(
        new Aluno("Caio", 7.5), new Aluno("Ana", 9.0), new Aluno("Bia", 9.0)));

Collections.sort(alunos);          // natural (Comparable): Ana, Bia, Caio
alunos.sort(null);                 // idem (null = ordem natural)

alunos.sort(Comparator.comparingDouble(Aluno::nota).reversed()   // nota decrescente
                      .thenComparing(Aluno::nome));              // desempate por nome
// Ana (9.0), Bia (9.0), Caio (7.5)
```

**Explicação:** `Comparator.comparingDouble(...)` cria o comparador pela chave; `.reversed()` inverte; `.thenComparing(...)` define o desempate. Esse estilo é mais claro e seguro que escrever `compare` à mão.

⚠️ **Atenção** — `compareTo`/`compare` devolvem **negativo** (primeiro vem antes), **zero** (equivalentes) ou **positivo** (primeiro vem depois). O valor exato não importa, só o sinal.

> 💡 **Pegadinha** — **não** compare inteiros com subtração: `(a, b) -> a - b` pode estourar (*overflow*) e ordenar errado. Use `Integer.compare(a, b)` ou `Comparator.comparingInt`.

> 💡 **Pegadinha** — ordenar uma lista de `List.of(...)` lança `UnsupportedOperationException`; ordenar uma lista cujos elementos **não** são `Comparable` (sem `Comparator`) lança `ClassCastException`; um elemento `null` na ordenação natural causa `NullPointerException`.

📚 [`Comparable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Comparable.html) · [`Comparator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Comparator.html) · [`List.sort`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#sort(java.util.Comparator))

---
# 15. Complexidade

*n* = número de elementos. Valores são **aproximados** (ordem de grandeza).

| Operação | Array | ArrayList | LinkedList |
| --- | --- | --- | --- |
| Acesso por índice | O(1) | O(1) | O(n) |
| Busca por valor (sem ordem) | O(n) | O(n) | O(n) |
| Busca binária (dados ordenados) | O(log n) | O(log n) | O(n) ¹ |
| Inserção no **final** | n/a (tamanho fixo) — recriar custa O(n) | O(1) amortizado | O(1) |
| Inserção no **início** | n/a — deslocar custa O(n) | O(n) | O(1) |
| Inserção no **meio** (por índice) | n/a — O(n) | O(n) | O(n) ² |
| Remoção no final | n/a — O(1) se só "esquecer" o último | O(1) | O(1) |
| Remoção no início | n/a — O(n) | O(n) | O(1) |
| Remoção por índice (meio) | n/a — O(n) | O(n) | O(n) ² |
| Remoção por valor | n/a — O(n) | O(n) | O(n) |
| Ordenação | O(n log n) | O(n log n) | O(n log n) ³ |

¹ `Collections.binarySearch` em lista **sem** `RandomAccess` faz O(n) percursos de nós e O(log n) comparações. · ² O(1) **somente** para religar os nós; achar a posição custa O(n). Via `ListIterator` já posicionado, cada inserção/remoção é O(1). · ³ `List.sort` copia para um array, ordena e reescreve a lista (a documentação cita isso para evitar O(n² log n) em listas encadeadas).

## Complexidade assintótica não é desempenho real

O O(·) ignora **constantes** e **hardware**. No dia a dia pesam:

- **Localidade de cache:** `ArrayList` é um array contíguo (rápido de percorrer); `LinkedList` salta entre objetos espalhados na memória.
- **Alocação e coletor de lixo:** cada nó do `LinkedList` é um objeto; cada `Integer` fora do cache também.
- **Boxing/unboxing:** `List<Integer>` × `int[]`.
- **Tamanho dos dados:** para *n* pequeno, a diferença quase nunca importa.
- **JIT e aquecimento da JVM:** microbenchmarks "caseiros" enganam.

✅ **Boa prática** — escolha pela **clareza e pelo padrão de acesso real**; se o desempenho importar, **meça** (por exemplo, com JMH) antes de trocar de estrutura.

---

# 16. Boas práticas modernas

1. ✅ **Declare pela interface**
   ```java
   List<String> nomes = new ArrayList<>();      // e não: ArrayList<String> nomes = ...
   ```
   Reduz acoplamento: trocar a implementação mexe em uma linha.
2. ✅ **Use generics e evite *raw types*** (`List<Usuario>`, nunca `List`).
3. ✅ **Escolha a estrutura pelo padrão real de acesso:** padrão = `ArrayList`; array para tamanho fixo/primitivos; `ArrayDeque` para fila/pilha.
4. ✅ **Prefira APIs modernas e claras:** `List.of`, `List.copyOf`, `removeIf`, `forEach`, `replaceAll`, `stream().toList()`, `getFirst()`/`getLast()` (Java 21+) em vez de `get(0)`/`get(size() - 1)`.
5. ✅ **Evite conversões desnecessárias** (array → lista → array). Se só precisa percorrer, percorra o que você já tem.
6. ✅ **Evite `LinkedList` sem necessidade concreta** (seção 6).
7. ✅ **Use coleções não modificáveis quando apropriado** e faça **cópia defensiva** na entrada/saída de classes.
8. ✅ **Cuidado com `null`:** devolva lista **vazia** (`List.of()`), não `null`; não coloque `null` em listas; lembre que `List.of` rejeita `null`.
9. ✅ **Não confunda `length` (array) com `size()` (coleção)** — e `length()` é método de `String`.
10. ✅ **Use `isEmpty()`** em vez de `size() == 0`.
11. ✅ **Dimensione quando souber:** `new ArrayList<>(n)` evita redimensionamentos.
12. ✅ **Receba o tipo mais genérico, devolva o mais útil:** parâmetro `Collection<? extends X>` ou `List<X>`; retorno `List<X>`.
13. ✅ **Compare conteúdo com `equals`** (`Arrays.equals` para arrays); nunca `==` em objetos.
14. ✅ **Remova durante iteração só com `removeIf` ou `Iterator.remove()`.**
15. ✅ **`var` com moderação:** `var nomes = new ArrayList<String>();` fixa o tipo em `ArrayList`; prefira o tipo explícito `List<String>` quando o contrato importa.
16. ✅ **Evite `Vector` e `Stack` em código novo** (a documentação de `Stack` recomenda `Deque`).

---

# 17. Erros comuns

## "Pegadinhas que caem em prova e aparecem em código real"

### 17.1 `length` × `size()` × `length()`

```java
int[] arr = {1, 2, 3};      arr.length        // CAMPO do array (sem parênteses)
List<Integer> l = List.of(1, 2, 3);  l.size() // MÉTODO de coleções
String s = "abc";           s.length()        // MÉTODO de String
```

### 17.2 `list.remove(1)`: índice ou valor?

```java
List<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 1));
nums.remove(1);                    // remove(int index)  → remove a POSIÇÃO 1 (o 20) → [10, 30, 1]
nums.remove(Integer.valueOf(1));   // remove(Object o)   → remove o VALOR 1          → [10, 30]

List<String> s = new ArrayList<>(List.of("a", "b", "c"));
s.remove(1);                       // índice → remove "b"
s.remove("a");                     // objeto → remove "a"
```

**Por quê:** existem duas sobrecargas, `remove(int)` e `remove(Object)`. O literal `1` é `int` e casa **sem boxing** com `remove(int)`. Em `List<String>` o argumento `1` também só pode ser índice (um `int` não é `String`), então a pegadinha só **dói** em `List<Integer>`.

### 17.3 Índices

```java
List<String> l = new ArrayList<>(10);   // capacidade 10, MAS size() == 0
l.set(0, "x");                          // IndexOutOfBoundsException (set não cria posição)
l.add(1, "x");                          // IndexOutOfBoundsException (índice > size)
l.add(0, "x");                          // OK (índice == size é permitido no add)
```

- *Off-by-one*: `i <= arr.length` ✗ · `i < arr.length` ✓.
- Array lança `ArrayIndexOutOfBoundsException`; `List` lança `IndexOutOfBoundsException`.

### 17.4 `null`

```java
String[] nomes = new String[3];
nomes[0].length();                  // NullPointerException (posições começam null)

List<Integer> l = new ArrayList<>(); l.add(null);
int x = l.get(0);                   // NullPointerException (unboxing de null)

List.of("a", null);                 // NullPointerException (List.of rejeita null)
List.of("a").contains(null);        // NullPointerException (em List.of)
```

### 17.5 `Arrays.asList`

```java
List<String> l = Arrays.asList("a", "b");
l.add("c");                         // UnsupportedOperationException
l.set(0, "z");                      // OK — e altera o array de origem, se houver
```
Ver seção 12 — é **tamanho fixo**, não "somente leitura".

### 17.6 Modificação durante a iteração e `ConcurrentModificationException`

```java
List<Integer> l = new ArrayList<>(List.of(1, 2, 3, 4));
for (Integer x : l) {
    if (x % 2 == 0) l.remove(x);    // ConcurrentModificationException
}
```

**Por quê:** o iterador do *for-each* detecta que a lista foi alterada **por fora dele** (comportamento *fail-fast*). Não precisa de várias threads: acontece em um único *thread*.

**Soluções:**

```java
l.removeIf(x -> x % 2 == 0);                       // ✅ mais simples

Iterator<Integer> it = l.iterator();               // ✅ Iterator.remove()
while (it.hasNext()) if (it.next() % 2 == 0) it.remove();
```

> 💡 **Pegadinha dentro da pegadinha** — remover o **penúltimo** elemento dentro de um *for-each* pode terminar o laço **sem** lançar exceção (o `hasNext()` passa a retornar `false`). A documentação diz que o *fail-fast* é *best-effort* e serve para **detectar bugs**, não como garantia: **nunca dependa** disso.

### 17.7 `==` × `equals`

```java
String a = new String("java"), b = new String("java");
a == b;                 // false (objetos diferentes)
a.equals(b);            // true

List<String> l1 = List.of("a"), l2 = new ArrayList<>(List.of("a"));
l1.equals(l2);          // true  → List.equals compara elementos + ordem, qualquer implementação
l1 == l2;               // false → referências diferentes

int[] x = {1}, y = {1};
x.equals(y);            // false! arrays usam equals de Object (identidade)
Arrays.equals(x, y);    // true
```

Também: `Integer` acima de 127 com `==` (seção 8.2). **Regra: objeto → `equals`; primitivo → `==`.**

### 17.8 Arrays × Listas (diferenças que confundem)

| | Array | List |
| --- | --- | --- |
| Tamanho | `arr.length` (campo) | `list.size()` (método) |
| Acesso | `arr[i]` | `list.get(i)` |
| `toString()` | Endereço (`[I@6d06d69c`) — use `Arrays.toString` | Conteúdo (`[1, 2, 3]`) |
| `equals` | **Identidade** — use `Arrays.equals` | **Conteúdo** |
| Covariância | Covariante (erro só em execução: `ArrayStoreException`) | Invariante (erro na compilação) |
| Primitivos | Sim | Não (boxing) |

### 17.9 Cópia de referências (cópia "rasa")

```java
int[] a = {1, 2, 3};
int[] b = a;            // MESMA referência (não é cópia)
b[0] = 99;              // a[0] também vira 99

List<Aluno> copia = new ArrayList<>(turma);   // lista NOVA, mas com os MESMOS objetos Aluno
// (se Aluno for mutável, alterar um aluno altera nas duas listas)

int[][] m = {{1, 2}, {3, 4}};
int[][] c = m.clone();  // cópia rasa: as LINHAS continuam compartilhadas
```

Outras duas armadilhas de compartilhamento:

```java
int[][] grade = new int[3][];
Arrays.fill(grade, new int[2]);        // as 3 linhas são o MESMO array
grade[0][0] = 9;                       // grade[1][0] e grade[2][0] também mudam

List<List<String>> lol = Collections.nCopies(3, new ArrayList<>());  // 3 referências à MESMA lista
```

### 17.10 `subList` é uma visão

`lista.subList(2, 5)` **não copia**: mudanças nela aparecem na lista original (e vice-versa). Se a lista original for alterada estruturalmente (tamanho) fora da sublista, o comportamento da sublista se torna **indefinido**. Para ter cópia: `new ArrayList<>(lista.subList(2, 5))`.

---

# 18. Exemplos práticos

*(Imports: `java.util.*`, `java.math.BigDecimal`. `record` exige Java 16+.)*

## 18.1 Lista de alunos

```java
record Aluno(String nome, double nota) {}

List<Aluno> turma = new ArrayList<>();
turma.add(new Aluno("Ana", 9.0));
turma.add(new Aluno("Bia", 5.5));
turma.add(new Aluno("Caio", 7.0));

turma.removeIf(a -> a.nota() < 6.0);                          // remove reprovados
turma.sort(Comparator.comparing(Aluno::nome));                // ordena por nome

Optional<Aluno> ana = turma.stream()
        .filter(a -> a.nome().equals("Ana"))
        .findFirst();                                         // busca sem retornar null
turma.forEach(a -> System.out.println(a.nome() + ": " + a.nota()));
```

**Boas práticas aplicadas:** variável pela interface · `record` imutável · `removeIf` (sem *ConcurrentModificationException*) · `Comparator` (sem lógica manual) · `Optional` em vez de `null`.

## 18.2 Lista de produtos

```java
record Produto(String nome, BigDecimal preco, int estoque) {}

List<Produto> produtos = List.of(                             // não modificável
        new Produto("Caneta",  new BigDecimal("2.50"),   100),
        new Produto("Caderno", new BigDecimal("18.90"),    0),
        new Produto("Mochila", new BigDecimal("120.00"),   5));

BigDecimal total = produtos.stream()
        .map(Produto::preco)
        .reduce(BigDecimal.ZERO, BigDecimal::add);            // 141.40

List<Produto> disponiveis = produtos.stream()
        .filter(p -> p.estoque() > 0)
        .sorted(Comparator.comparing(Produto::preco))
        .toList();                                            // Caneta, Mochila
```

**Boas práticas aplicadas:** `BigDecimal` para dinheiro (nunca `double`) · lista não modificável · o Stream **não altera** a lista original.

## 18.3 Notas de estudantes (array de primitivos)

```java
double[] notas = {7.5, 9.0, 6.0, 8.5};

double soma = 0;
for (double n : notas) soma += n;
double media = soma / notas.length;                           // 7.75

double maior = Arrays.stream(notas).max().orElse(0.0);        // 9.0 (orElse trata array vazio)

double[] ordenadas = notas.clone();                           // cópia para não perder a ordem original
Arrays.sort(ordenadas);                                       // [6.0, 7.5, 8.5, 9.0]
```

**Por que array aqui:** tamanho conhecido e dados primitivos — sem boxing.

## 18.4 Processamento de números

```java
List<Integer> numeros = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));

numeros.removeIf(n -> n % 2 != 0);                            // [2, 4, 6]
numeros.replaceAll(n -> n * n);                               // [4, 16, 36]
int soma = numeros.stream().mapToInt(Integer::intValue).sum();// 56
```

## 18.5 Ordenação de objetos (ranking)

```java
List<Aluno> ranking = new ArrayList<>(List.of(
        new Aluno("Caio", 9.0), new Aluno("Ana", 9.0), new Aluno("Bia", 7.0)));

ranking.sort(Comparator.comparingDouble(Aluno::nota).reversed()   // maior nota primeiro
                       .thenComparing(Aluno::nome));              // empate → ordem alfabética
// Ana (9.0), Caio (9.0), Bia (7.0)
```

---

# 19. Cheat Sheet

## "Tudo que preciso lembrar" (o que realmente precisa ser memorizado)

| Conceito | Regra essencial |
| --- | --- |
| **Array** | Objeto de tamanho **fixo**, índices `0..length-1`, aceita primitivos; elementos começam com valor padrão (`0`, `false`, `null`) |
| **`length`** | **Campo** do array (`a.length`); `String` usa `length()`; coleções usam `size()` |
| **`List`** | **Interface**: sequência ordenada, indexada, com duplicatas; estende `SequencedCollection` desde o Java 21 |
| **`ArrayList`** | Array redimensionável; `get` O(1), `add` no fim O(1) amortizado; **escolha padrão** |
| **`LinkedList`** | Lista duplamente encadeada (+ `Deque`); `get` O(n); vantagem só em pontas/iterador; **raramente a melhor escolha** |
| **`size()`** | Nº de elementos da coleção (≠ capacidade interna do `ArrayList`) |
| **`Arrays`** | Utilitários para **arrays**: `toString`, `sort`, `copyOf`, `fill`, `equals`, `binarySearch`, `asList`, `stream` |
| **`Collections`** | Utilitários para **coleções**: `sort`, `reverse`, `shuffle`, `min`, `max`, `frequency`, `unmodifiableList` |
| **`Comparator`** | Ordem **externa**, várias possíveis: `compare(a, b)`; `Comparator.comparing(...).thenComparing(...)` |
| **`Comparable`** | Ordem **natural**, uma por classe: `compareTo(outro)` na própria classe |
| **`List.of`** | **Não modificável**, sem `null` (Java 9+); `add/remove/set` → `UnsupportedOperationException` |
| **`Arrays.asList`** | Tamanho **fixo**, ligada ao array: `set` ✅, `add/remove` ❌; com `int[]` vira `List<int[]>` |
| **Generics** | Só tipos de **referência** (`List<Integer>`, nunca `List<int>`); invariantes; evite *raw types* |

**Regras de bolso:**
`remove(1)` em `List<Integer>` = **índice** · `==` em objetos = **identidade** · `Arrays.toString(a)` para imprimir array · `removeIf` para remover enquanto percorre · declare pela interface · `unmodifiableList` = **visão**, `List.copyOf` = **cópia**.

---

# 20. Perguntas rápidas

1. **Array possui tamanho fixo?** Sim. O tamanho é definido na criação e não muda.
2. **Qual a diferença entre `length` e `size()`?** `length` é campo de **array**; `size()` é método de **coleções** (`List`, `Set`...). `String` usa `length()`.
3. **`List` é classe ou interface?** **Interface.** Não dá para fazer `new List<>()`.
4. **`ArrayList` é classe ou interface?** **Classe** concreta que implementa `List`.
5. **Quando usar `ArrayList`?** Como padrão para sequências que mudam de tamanho: acesso por índice rápido e `add` no fim O(1) amortizado.
6. **Quando `LinkedList` pode fazer sentido?** Muitas inserções/remoções no ponto do `ListIterator` em lista grande, ou necessidade de `List` + `Deque`. Para fila/pilha, prefira `ArrayDeque`.
7. **`List<Integer>` aceita `int`?** Aceita via **autoboxing**, mas armazena objetos `Integer`. `List<int>` não compila.
8. **O que é autoboxing?** Conversão automática de primitivo para wrapper (`int` → `Integer`); o inverso é *unboxing*.
9. **`Arrays.asList` cria uma `ArrayList`?** Não a `java.util.ArrayList`: cria uma lista de **tamanho fixo** ligada ao array (`set` funciona; `add`/`remove` lançam `UnsupportedOperationException`).
10. **`List.of` permite `add`?** **Não** (`UnsupportedOperationException`). Também não permite `null` nem `set`.
11. **O que faz `Collections.sort`?** Ordena uma `List` in place pela ordem natural (ou por um `Comparator`); é estável.
12. **O que faz `Arrays.sort`?** Ordena um **array** in place (primitivos ou objetos; objetos com `Comparator` opcional).
13. **Qual o valor padrão de `new int[3]` e de `new String[3]`?** `[0, 0, 0]` e `[null, null, null]`.
14. **Que exceção ocorre com índice inválido em array? E em `List`?** `ArrayIndexOutOfBoundsException` e `IndexOutOfBoundsException`.
15. **`Map` faz parte da hierarquia `Collection`?** Não. `Map` faz parte da Collections Framework, mas não estende `Collection`.
16. **Diferença entre `Comparable` e `Comparator`?** `Comparable` = ordem natural dentro da classe (`compareTo`). `Comparator` = ordem externa, várias possíveis (`compare`).
17. **O que `list.remove(1)` faz em `List<Integer>`?** Remove o elemento da **posição** 1. Para remover o **valor** 1: `list.remove(Integer.valueOf(1))`.
18. **`Collections.unmodifiableList` é cópia?** Não, é uma **visão**: mudanças na lista original aparecem nela.
19. **O que causa `ConcurrentModificationException`?** Alterar a coleção (por fora do iterador) enquanto ela é percorrida, inclusive em um único *thread*. Use `removeIf` ou `Iterator.remove()`.
20. **`new Aluno[3]` cria 3 alunos?** Não: cria 3 **referências `null`**.
21. **`array1.equals(array2)` compara o conteúdo?** Não, compara **identidade**. Use `Arrays.equals`.
22. **Diferença entre `Collection` e `Collections`?** `Collection` é a interface-raiz; `Collections` é a classe utilitária com métodos `static`.
23. **Como converter `List<String>` em `String[]`?** `lista.toArray(new String[0])` ou, no Java 11+, `lista.toArray(String[]::new)`.
24. **Complexidade de `get(i)` em `ArrayList` e em `LinkedList`?** O(1) e O(n).
25. **Uma lista não modificável é sempre imutável?** Não: se os **elementos** forem mutáveis, o conteúdo pode "mudar".

---

# 📚 Referências oficiais (Java SE 25)

**Linguagem**
- [JLS SE 25 – Cap. 10: Arrays](https://docs.oracle.com/javase/specs/jls/se25/html/jls-10.html) (§10.5 `ArrayStoreException`)
- [JLS §4.12.5 – Valores iniciais](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.12.5) · [JLS §5.1.7 – Boxing](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.7) · [JLS §15.10.1 – Criação de arrays](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.10.1)

**API (`java.util` / `java.lang`)**
- [`List`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html) (inclui a seção *Unmodifiable Lists*, `List.of`, `List.copyOf`, `sort`, `toArray`)
- [`ArrayList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html) · [`LinkedList`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html) · [`ArrayDeque`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayDeque.html)
- [`Arrays`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Arrays.html) · [`Collections`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collections.html)
- [`Collection`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collection.html) · [`SequencedCollection`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/SequencedCollection.html) · [`Iterable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Iterable.html) · [`Iterator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Iterator.html) · [`ListIterator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ListIterator.html) · [`RandomAccess`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/RandomAccess.html)
- [`Comparable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Comparable.html) · [`Comparator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Comparator.html) · [`Integer`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Integer.html) · [Pacote `java.util` (visão geral da Collections Framework)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html)

**Tutoriais e versões**
- [The Java Tutorials – Collections](https://docs.oracle.com/javase/tutorial/collections/index.html) · [Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
- [Oracle Java SE Support Roadmap](https://www.oracle.com/java/technologies/java-se-support-roadmap.html) (LTS: 8, 11, 17, 21, 25)

> **Nota de confiabilidade:** itens marcados como *detalhe de implementação* (por exemplo, o fator de crescimento do `ArrayList` ou o algoritmo de ordenação por trás de `Arrays.sort`) descrevem o OpenJDK e **não** são garantidos pela especificação, que pode variar entre versões e fornecedores.
