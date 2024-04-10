#include <stdio.h>
#include <stdlib.h>

int main() {
	float media;
	
	printf("insira a media: \n");
	scanf("%f",&media);
	
	if(media>=7){
		printf("Aprovado!\n");
	}
	else {
		printf("Reprovado!\n");
	}
}
