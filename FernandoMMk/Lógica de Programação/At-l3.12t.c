#include <stdio.h>

int main() {
    // Declaração das variáveis com nomes mais descritivos
    float numero, soma = 0.0, fatorial = 1.0;

    // Solicita ao usuário que insira um número
    printf("Digite um número positivo: ");
    scanf("%f", &numero);

    // Verifica se o número é não negativo
    if (numero <= 0) {
        printf("Erro: O número deve ser positivo.");
    } else {
        // Calcula a soma da série
        for (float i = 1.0; i <= numero; i++) {
            // Calcula o fatorial de i
            for (float j = i; j >= 1; j--) {
                fatorial *= j;
            }
            
            // Adiciona o termo 1/fatorial à soma
            soma += 1.0 / fatorial;
            
            // Reinicia o fatorial para o próximo termo da série
            fatorial = 1.0;
        }

        // Exibe o resultado da soma da série
        printf("Resultado da soma da série: %f", soma);
    }

    return 0;
}

