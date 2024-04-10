#include <stdio.h>
#include <string.h>

int main() {
    char str1[100], str2[100], str3[200];

    printf("Digite a primeira string: ");
    fgets(str1, sizeof(str1), stdin);

    printf("Digite a segunda string: ");
    fgets(str2, sizeof(str2), stdin);

    strcpy(str3, str1);
    strcat(str3, str2);

    printf("String concatenada: %s", str3);
    
}

