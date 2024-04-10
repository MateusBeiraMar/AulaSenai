#include <stdio.h>
#include <string.h>
#include <locale.h>

int main(){
	setlocale(LC_ALL, "Portuguese");
	
	int i, dia_invalid, cont[5] = {8,8,8,8,8};
	char str[5], dias_semana[5][4] = {"seg", "ter", "qua", "qui", "sex"};
	
	while(1){
		
		printf("Informe o dia que deseja realizar a consulta\n");
		fgets(str, sizeof(str), stdin);
		printf("\n");
		
		str[strcspn(str, "\n")] = 0;
		
		dia_invalid = 0;
		
		for(i=0;i<5;i++){
			if(strcmp(str, dias_semana[i]) == 0){
				if(cont[i]<=18){
					printf("Próximo horário livre\n");
					printf("%d\n",cont[i]);
					cont[i]++;
				}else{
					printf("Agenda lotada neste dia\n");
					break;
				}
			}else{
				dia_invalid++;
				if(dia_invalid == 5){
					printf("Informe o dia da semana usando apenas três letras");
					return;
				}
			}
		}
		printf("\n");
	}
	
}
