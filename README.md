# Batalha dos Algoritmos de Ordenação --- Selection Sort

Projeto desenvolvido em Java para a disciplina **Projeto e Análise de
Algoritmos**. Este repositório contém a implementação individual do
algoritmo **Selection Sort**, a geração de entradas, a execução dos
experimentos e a exportação dos resultados para CSV.

> **Escopo:** este repositório documenta a parte individual referente ao
> Selection Sort. Para a entrega final em grupo, os códigos dos demais
> integrantes (Bubble, Insertion, Merge e Quick Sort, conforme a divisão
> do grupo) devem ser integrados e comparados usando as mesmas entradas
> e o mesmo protocolo experimental.

## 1. Objetivo

Implementar o Selection Sort para ordenar vetores de inteiros em ordem
crescente e avaliar: - quantidade de comparações; - quantidade de
trocas; - tempo de execução em nanossegundos; - validação do vetor
ordenado.

## 2. Tecnologias

-   Java JDK 21
-   Visual Studio Code
-   Terminal PowerShell (Windows)
-   CSV para armazenar os resultados
-   Microsoft Excel para tabelas dinâmicas e gráficos

## 3. Estrutura do projeto

``` text
BatalhaAlgoritmos/
├── src/
│   ├── SortingAlgorithm.java
│   ├── SelectionSort.java
│   ├── GeradorDados.java
│   ├── Experimentos.java
│   └── Main.java
├── out/                         # arquivos .class gerados na compilação
└── resultados/
    └── resultados_selection_sort.csv
```

A pasta `out/` e os arquivos compilados podem ser recriados a qualquer
momento; não são necessários para executar o projeto.

## 4. Como executar

É necessário ter o JDK 21 instalado e configurado no PATH.

Abra o terminal na pasta raiz do projeto e execute:

### Windows / PowerShell

``` powershell
javac -d out src/*.java
java -cp out Main
```

Se a pasta `out` ainda não existir, crie-a antes da compilação:

``` powershell
New-Item -ItemType Directory -Force out
javac -d out src/*.java
java -cp out Main
```

Ao terminar, o programa cria a pasta `resultados` (caso não exista) e
grava:

``` text
resultados/resultados_selection_sort.csv
```

O arquivo CSV usa ponto e vírgula (`;`) como separador. No Excel,
escolha esse delimitador ao importar o arquivo.

## 5. Como os experimentos são realizados

-   Tamanhos: 100, 1.000, 5.000, 10.000 e 50.000 elementos.
-   Tipos de entrada: aleatória, crescente e decrescente.
-   Repetições: 5 execuções para cada combinação de tamanho e tipo.
-   Aquecimento: a primeira execução é descartada.
-   Média: calculada com as quatro execuções restantes.
-   Validação: o resultado é comparado com `Arrays.sort()` e também
    verificado pelo método `isSorted()`.

O limite de 50.000 elementos é usado porque Selection Sort possui custo
quadrático e o enunciado limita os algoritmos O(n²) a esse tamanho.

## 6. Colunas do CSV

  Coluna              Significado
  ------------------- -----------------------------------------------
  Algoritmo           Nome do algoritmo executado
  Tipo                Tipo de entrada
  Tamanho             Quantidade de elementos do vetor
  Comparacoes_Media   Média de comparações nas execuções medidas
  Trocas_Media        Média de trocas nas execuções medidas
  Tempo_Medio_ns      Tempo médio em nanossegundos
  Execucoes_Medidas   Número de execuções consideradas na média (4)

## 7. Complexidade do Selection Sort

-   Melhor caso: Θ(n²)
-   Caso médio: Θ(n²)
-   Pior caso: Θ(n²)
-   Espaço auxiliar: O(1)

O algoritmo percorre a parte ainda não ordenada para encontrar o menor
elemento. Por isso, o número de comparações não diminui quando a entrada
já está ordenada.

Para um vetor com `n` elementos, o número de comparações é:

``` text
n * (n - 1) / 2
```

## 8. Observações sobre os resultados

O tempo de execução pode variar conforme processador, sistema
operacional, processos em segundo plano, aquecimento da JVM e
otimizações do ambiente Java. Compare os algoritmos apenas quando
executados no mesmo ambiente e com as mesmas entradas.

A medição de memória auxiliar deste algoritmo é teórica: o Selection
Sort ordena o próprio vetor e utiliza apenas algumas variáveis
temporárias, portanto seu espaço auxiliar é O(1). O vetor de entrada
ocupa O(n) espaço, mas não é memória auxiliar criada pelo algoritmo.

## 9. Trabalho em grupo

Na versão final integrada, todos os algoritmos devem: 1. implementar a
interface comum `SortingAlgorithm`; 2. receber cópias equivalentes das
mesmas entradas; 3. seguir o mesmo protocolo de cinco execuções,
descartando a primeira; 4. registrar comparações, trocas/movimentos e
tempo; 5. validar o resultado ordenado.

## 10. Autor

-   Aluno(a): **\[preencher nome\]**
-   Curso: Sistemas de Informação
-   Instituição: Unisales
-   Disciplina: Projeto e Análise de Algoritmos
-   Professor: Alexandre Barbosa de Souza
