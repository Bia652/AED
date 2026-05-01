# ✈️ Projeto AED - Análise de Rede de Voos

Este projeto em Java, desenvolvido para a disciplina de Algoritmos e Estruturas de Dados (AED), processa um grande volume de dados de voos dos EUA (baseado no *nycflights13*) para responder a consultas sobre rotas, horários e ligações.


## Estruturas de Dados Principais

O sistema foi desenhado para ser eficiente em tempo e memória, utilizando as seguintes estruturas:

* **Árvore Binária de Pesquisa (`TreeSet`):** Guarda o registo dos voos. Graças a um comparador customizado (`FlightComparator`), **os voos estão ordenados primeiro por ordem alfabética de destino, e só depois por data e hora de chegada**.
* **Grafos (Lista de Adjacências):** A rede de rotas é modelada usando um `HashMap<String, ArrayList<String>>`, ligando rapidamente cada aeroporto de origem à lista de todos os seus destinos diretos.
* **Filas (`Queue`):** Utilizadas para gerir a ordem de exploração dos aeroportos nos algoritmos de travessia do grafo.


## Funcionalidades e Implementação

### Tarefa 1 (Q1) - Encontrar o Último Voo
Reporta a hora da última chegada a um aeroporto específico numa determinada data.
* **Como foi feito:** O programa cria um "voo de pesquisa" fictício no último minuto do dia (23:59) e utiliza a função `tree.floor()` do `TreeSet` para encontrar imediatamente o voo real que ocorreu antes desse instante limite.

### Tarefa 2 (Q2) - Aeroportos Alcançáveis
Reporta todos os aeroportos que são alcançáveis, direta ou indiretamente, a partir de uma origem.
* **Como foi feito:** Aplica um algoritmo **BFS** (Pesquisa em Largura) a partir do grafo de voos para navegar por todas as ligações. Os resultados são guardados num novo `TreeSet` para garantir que o output final seja automaticamente por ordem alfabética.

### Tarefa 3 (Q3) - Rota Mais Curta
Reporta o número mínimo de escalas/voos necessários para viajar entre uma origem e um destino.
* **Como foi feito:** Usa também o algoritmo **BFS** no grafo, pois este explora as rotas "nível a nível" (primeiro voos diretos, depois com uma ligação, etc.). O primeiro caminho a atingir o destino é matematicamente o mais curto.


## Como Compilar e Executar

**1. Compilar:** No terminal, navegue até ao diretório raiz do projeto e compile o ficheiro Java:
```bash
javac ProjetoAED.java
