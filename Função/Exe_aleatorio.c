#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <locale.h>

int num_aleatorio(int min, int max){
	return(min + (rand() % max));
}

int main(){
	setlocale(LC_ALL, "Portuguese");
	int num_digitado, num_gerado;
	
	srand(time(NULL));
	num_gerado = num_aleatorio(1, 10);
	
	printf("Adivinhe o num gerado entre 1 e 10\n");
	
	do{
		scanf("%d",&num_digitado);
		if(num_digitado == num_gerado){
			printf("Parabéns vc acertou");
			return;
		}else if(num_digitado > num_gerado){
			printf("O num gerado é menor\n");
		}else{
			printf("O num gerado é maior\n");
		}
	}while(1);
	
	
}
