#include <stdio.h>
#include <string.h>

void removeEspacos(char* str) {
    int i,count = 0;

    for (i = 0; str[i]; i++) {
        if (str[i] != ' ') {
            str[count++] = str[i];
        }
    }

    str[count] = '\0';
}

int main() {
    char str[100];

    printf("Digite uma string: ");
    fgets(str, sizeof(str), stdin);
    str[strcspn(str, "\n")] = 0;

    removeEspacos(str);

    printf("String sem espaços: %s\n", str);

    return 0;
}

