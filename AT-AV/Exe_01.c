#include <stdio.h>

#define TAM 5

int main(){
    char str[TAM] = "legal";
    
    for(int i = TAM-1; i >= 0; i--){
        printf("%c", str[i]);
    }
}

