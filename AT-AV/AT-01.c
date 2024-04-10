#include <stdio.h>
#include <string.h>
#include <locale.h>

void verificarAgenda(int cont[], int num){
	int horas_dia[10] = {8,9,10,11,12,14,15,16,17,18};
	
    if(cont[num] < 10){
        printf("Próximo Horário Livre\n");
        printf("%d\n", horas_dia[cont[num]]);
        cont[num]++;
    } else {
        printf("Agenda lotada neste dia\n");
    }
}


int main(){
	int cont[5] = {0,0,0,0,0};
	char dias_semana[50];
	
	setlocale(LC_ALL, "Portuguese");
	
	do{
		printf("informe o dia que deseja realizar a consulta\n");
		fgets(dias_semana, sizeof(dias_semana), stdin);
		printf("\n");
		
		dias_semana[strcspn(dias_semana, "\n")] = 0;
		
		if(strcmp(dias_semana, "seg") == 0 || strcmp(dias_semana, "ter") == 0 || strcmp(dias_semana, "qua") == 0 || strcmp(dias_semana, "qui") == 0 || strcmp(dias_semana, "sex") == 0){
			if(strcmp(dias_semana, "seg") == 0){
				verificarAgenda(cont, 0);
			}
			if(strcmp(dias_semana, "ter") == 0){
				verificarAgenda(cont, 1);
			}
			if(strcmp(dias_semana, "qua") == 0){
				verificarAgenda(cont, 2);
			}
			if(strcmp(dias_semana, "qui") == 0){
				verificarAgenda(cont, 3);
			}
			if(strcmp(dias_semana, "sex") == 0){
				verificarAgenda(cont, 4);
			}
		}else{
			printf("Digite os dias da semana com três letras");
			break;
		}
		printf("\n");
	}while(1);
	
}

