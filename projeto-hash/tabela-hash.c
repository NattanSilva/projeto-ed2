#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define M 11

// Estrutura do aluno
typedef struct Aluno {
    int matricula;
    char nome[50];
    int idade;
    struct Aluno *prox;
} Aluno;

Aluno* tabela[M];  // tabela hash

// Função hash
int hash(int chave) {
    return chave % M;
}

// Verifica se já existe matrícula
int existeMatricula(int matricula) {
    int h = hash(matricula);
    Aluno *aux = tabela[h];

    while (aux != NULL) {
        if (aux->matricula == matricula) {
            return 1;  // existe
        }
        aux = aux->prox;
    }
    return 0;  // não existe
}

// Inserir aluno
void inserirAluno() {
    int matricula, idade;
    char nome[50];

    printf("\nDigite a matricula: ");
    scanf("%d", &matricula);

    if (existeMatricula(matricula)) {
        printf("Erro: Ja existe um aluno com essa matricula!\n");
        return;
    }

    printf("Digite o nome: ");
    scanf(" %[^\n]", nome);

    printf("Digite a idade: ");
    scanf("%d", &idade);

    int h = hash(matricula);

    Aluno *novo = (Aluno*) malloc(sizeof(Aluno));
    novo->matricula = matricula;
    strcpy(novo->nome, nome);
    novo->idade = idade;
    novo->prox = NULL;

    // Inserir no fim da lista
    if (tabela[h] == NULL) {
        tabela[h] = novo;
    } else {
        Aluno *aux = tabela[h];
        while (aux->prox != NULL) {
            aux = aux->prox;
        }
        aux->prox = novo;
    }

    printf("Aluno inserido com sucesso!\n");
}

// Buscar aluno
void buscarAluno() {
    int matricula;
    printf("\nDigite a matricula para buscar: ");
    scanf("%d", &matricula);

    int h = hash(matricula);
    Aluno *aux = tabela[h];

    while (aux != NULL) {
        if (aux->matricula == matricula) {
            printf("\nAluno encontrado!\n");
            printf("Matricula: %d\n", aux->matricula);
            printf("Nome: %s\n", aux->nome);
            printf("Idade: %d\n", aux->idade);
            return;
        }
        aux = aux->prox;
    }

    printf("Aluno nao encontrado.\n");
}

// Remover aluno
void removerAluno() {
    int matricula;
    printf("\nDigite a matricula para remover: ");
    scanf("%d", &matricula);

    int h = hash(matricula);
    Aluno *aux = tabela[h];
    Aluno *ant = NULL;

    while (aux != NULL) {
        if (aux->matricula == matricula) {
            if (ant == NULL)
                tabela[h] = aux->prox;  // remove do início
            else
                ant->prox = aux->prox;  // remove do meio/fim

            free(aux);
            printf("Aluno removido com sucesso!\n");
            return;
        }
        ant = aux;
        aux = aux->prox;
    }

    printf("Aluno nao encontrado.\n");
}

// Exibir tabela hash
void exibirTabela() {
    printf("\n===== TABELA HASH =====\n");
    for (int i = 0; i < M; i++) {
        printf("[%d] -> ", i);
        Aluno *aux = tabela[i];
        if (aux == NULL) {
            printf("NULL\n");
        } else {
            while (aux != NULL) {
                printf("(Mat: %d, Nome: %s, Idade: %d) -> ",
                       aux->matricula, aux->nome, aux->idade);
                aux = aux->prox;
            }
            printf("NULL\n");
        }
    }
}

// Menu principal
int main() {
    // inicializar tabela com NULL
    for (int i = 0; i < M; i++)
        tabela[i] = NULL;

    int op;

    do {
        printf("\n===== MENU =====\n");
        printf("1 - Inserir novo aluno\n");
        printf("2 - Buscar aluno\n");
        printf("3 - Remover aluno\n");
        printf("4 - Exibir tabela hash\n");
        printf("5 - Encerrar sistema\n");
        printf("Escolha uma opcao: ");
        scanf("%d", &op);

        switch (op) {
            case 1:
                inserirAluno();
                break;

            case 2:
                buscarAluno();
                break;

            case 3:
                removerAluno();
                break;

            case 4:
                exibirTabela();
                break;

            case 5:
                printf("Encerrando sistema...\n");
                break;

            default:
                printf("Opcao invalida!\n");
        }

    } while (op != 5);

    return 0;
}
