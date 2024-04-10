#include <stdio.h>
#include <string.h>

#define MAX_STRINGS 10
#define MAX_LENGTH 100

int main() {
    char strings[MAX_STRINGS][MAX_LENGTH];
    int n,i;

    printf("Quantas strings você deseja inserir (máximo %d): ", MAX_STRINGS);
    scanf("%d", &n);
    getchar();

    printf("Digite as strings, uma por linha:\n");
    for (i = 0; i < n; i++) {
        fgets(strings[i], MAX_LENGTH, stdin);
        strings[i][strcspn(strings[i], "\n")] = 0;
    }

    int min_index = 0, max_index = 0;
    for (i = 1; i < n; i++) {
        if (strlen(strings[i]) < strlen(strings[min_index])) {
            min_index = i;
        }
        if (strlen(strings[i]) > strlen(strings[max_index])) {
            max_index = i;
        }
    }

    printf("A menor string é: %s\n", strings[min_index]);
    printf("A maior string é: %s\n", strings[max_index]);

    return 0;
}

