#include <stdio.h>
#include <string.h>

void replaceSubstring(char* string, char* sub, char* new_sub) {
    char buffer[1024] = {0};
    char* insert_point = &buffer[0];
    const char* tmp = string;
    size_t needle_len = strlen(sub);
    size_t repl_len = strlen(new_sub);

    while (1) {
        const char* p = strstr(tmp, sub);

        if (p == NULL) {
            strcpy(insert_point, tmp);
            break;
        }

        memcpy(insert_point, tmp, p - tmp);
        insert_point += p - tmp;

        memcpy(insert_point, new_sub, repl_len);
        insert_point += repl_len;

        tmp = p + needle_len;
    }

    strcpy(string, buffer);
}

int main() {
    char string[1024], sub[1024], new_sub[1024];

    printf("Digite a string original: ");
    fgets(string, sizeof(string), stdin);
    string[strcspn(string, "\n")] = 0;

    printf("Digite a substring a ser substituída: ");
    fgets(sub, sizeof(sub), stdin);
    sub[strcspn(sub, "\n")] = 0;

    printf("Digite a nova substring: ");
    fgets(new_sub, sizeof(new_sub), stdin);
    new_sub[strcspn(new_sub, "\n")] = 0;

    replaceSubstring(string, sub, new_sub);

    printf("Nova string: %s\n", string);

    return 0;
}

