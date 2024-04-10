#include <stdio.h>
#include <stdlib.h>

int main() {
	float n,n2,n3,media;
	
	printf("informe as notas: \n");
	scanf("%f%f%f",&n,&n2,&n3);
	
	media=(n+n2+n3)/3;
	
	if(media>=7){
		printf("Aluno Aprovado: %f",media);
	}
	else if(media<7){
		printf("Aluno em Exame: %f",media);
	}
	else if(media<=3){
		printf("Aluno Reprovado: %f",media);
	}
}
