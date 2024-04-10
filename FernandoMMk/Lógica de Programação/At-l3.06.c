#include <stdio.h>

int main(){
	float num,cont;
	
	do{
		scanf("%f",&num);
		if(num<0){
			printf("num negativo \n");
			continue;
		}
		cont=cont+num;
	}
	while(num!=0);
	
	printf("Resultado: %.2f\n",cont);
}
