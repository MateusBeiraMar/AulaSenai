#include <stdio.h>

int main(){
	int idade,criancas=0,adultos=0,idosos=0;
	
	do{
		printf("Informe a idade: ");
		scanf("%d",&idade);
		if((idade<=12)&&(idade>0)){
			criancas++;
		}
		else if((idade<=60)&&(idade>0)){
			adultos++;
		}
		else if((idade>60)&&(idade>0)){
			idosos++;
		}
	}
	while(idade>0);
	
	printf("Criancas: %d\n",criancas);
	printf("Adultos: %d\n",adultos);
	printf("Idosos: %d\n",idosos);
}
