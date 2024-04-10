#include <stdio.h>
#include <string.h>

int main() {
    char str[100], delim[2];
    char *token;

    printf("Digite uma string: ");
    fgets(str, sizeof(str), stdin);
    str[strcspn(str, "\n")] = 0;

    printf("Digite o caractere delimitador: ");
    fgets(delim, sizeof(delim), stdin);
    delim[strcspn(delim, "\n")] = 0;

    printf("Substrings:\n");
    token = strtok(str, delim);
    while (token != NULL) {
        printf("%s\n", token);
        token = strtok(NULL, delim);
    }

    return 0;
}

