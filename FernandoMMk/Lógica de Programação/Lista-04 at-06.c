#include <stdio.h>
#define TAM 1

int main(){
	float v[TAM],c[TAM],soma[TAM];
	int i;
	
	for(i=0;i<=TAM;i++){
		scanf("%f%f",&v[i],&c[i]);
	}
	for(i=0;i<=TAM;i++){
		soma[TAM]=v[i]+c[i];
		printf("Resultado do vetor num %d: %f\n",i,soma[TAM]);
	}
}
