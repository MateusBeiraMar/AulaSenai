#include <stdio.h>
#include <string.h>
#include <stdlib.h>

int conta_palavras(char *str) {
    int count = 0;
    char *token = strtok(str, " ");

    while (token != NULL) {
        count++;
        token = strtok(NULL, " ");
    }

    return count;
}

int main() {
    char str[100];
    printf("Digite uma frase: ");
    fgets(str, 100, stdin);
    str[strlen(str) - 1] = '\0'; // Remove o '\n' do final da string

    printf("Número de palavras: %d\n", conta_palavras(str));

    return 0;
}

