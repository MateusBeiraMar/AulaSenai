#include <stdio.h>
#include <string.h>
#include <locale.h>

int main(){
	char str[3][20],*maior,*menor;
	int i,j;
	setlocale(LC_ALL,"Portuguese");
	
	for(i=0;i<3;i++){
		fgets(str[i],sizeof(str),stdin);
	}
	
	menor = maior = str[0];
	for(i=0;i<3;i++){
		if(strlen(str[i]) > strlen(maior)){
			maior=str[i];
			
		}
		else if(strlen(str[i]) < strlen(menor)){
			menor=str[i];
		}
	}
	
	printf("menor: %s",menor);
	printf("maior: %s",maior);
	
}
