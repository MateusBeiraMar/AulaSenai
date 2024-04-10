#include <stdio.h>
#include <string.h>


int main(){
	int i, num, quarto[10];
	char opcao[4][100] = {"1 - Reservar um quarto", "2 - Cancelar uma reserva",
	 "3 - Verificar o status de um quarto", "4 - Sair do programa"}, quarto_status[10][100],nome[20];
	
	for(i=0;i<10;i++){
		strcpy(quarto_status[i], "Desocupado");
		quarto[i] = i+1;
	}
	  
	do{
		
	for(i=0;i<4;i++){
		printf("%s\n",opcao[i]);
	}
	printf("\n");
	
	scanf("%d",&num);
	printf("\n");
	
	if(num == 1){
		printf("Num Quarto e Status\n\n");
		for(i=0;i<10;i++){
			printf("%d %s\n",quarto[i],quarto_status[i]);
		}
		printf("\n");
		
		printf("informe o num do quarto que deseja reservar e o seu nome\n");
		scanf("%d\n",&num);
		fgets(nome,sizeof(nome),stdin);
		
		strcpy(quarto_status[num-1], "Ocupado por ");
		strcat(quarto_status[num-1], nome);
		num = 0;
	}
	printf("\n");
	
	}while(1);
}
