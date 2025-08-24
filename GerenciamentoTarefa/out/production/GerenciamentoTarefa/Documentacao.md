# 📌 Ideia do Projeto

Um board de tarefas é parecido com o Trello: você tem colunas (listas) e dentro delas cartões (tarefas).
Exemplo de colunas:
- A Fazer
- Em Andamento
- Concluído

O usuário pode criar tarefas, mover de uma coluna para outra e visualizar o progresso do trabalho.

# ⚙️ Estrutura do Projeto em Java
1. Classe Tarefa
- atributos: título, descrição, status (A FAZER, EM ANDAMENTO, CONCLUÍDO).
- métodos: editar, mudar status.

2. Classe Board
- armazena listas de tarefas separadas por status.
- métodos: adicionar tarefa, mover tarefa, listar tarefas.

3. Interface gráfica(Swing ou javaFX)
- Mostrar colunas na tela.
- Botões para adicionar **Tarefa, Editar, Mover**.

# 🖥️ Como o Usuário Usaria
Explicação simples para alguém leigo:

1. Abra o programa e você verá 3 colunas:

    👉 A Fazer | 👉 Em Andamento | 👉 Concluído

2. Clique em “Nova Tarefa” para criar uma.

- Digite o título e a descrição.

- Ela aparecerá na coluna A Fazer.

3. Quando começar a trabalhar, selecione a tarefa e clique em “Mover para Em Andamento”.

4. Quando terminar, clique em “Mover para Concluído”.

5. Assim, você acompanha o progresso visualmente.




