#include <stdio.h>
#include <string.h>

int main() {
    char str[100], ch;
    int i,count = 0;

    printf("Digite uma string: ");
    fgets(str, sizeof(str), stdin);

    printf("Digite a letra que deseja contar: ");
    scanf("%c", &ch);

    for (i = 0; str[i] != '\0'; i++) {
        if (str[i] == ch) {
            count++;
        }
    }

    printf("A letra '%c' ocorre %d vezes na string.\n", ch, count);

    return 0;
}

