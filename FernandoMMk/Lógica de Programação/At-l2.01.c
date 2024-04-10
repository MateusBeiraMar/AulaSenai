#include <stdio.h>
#include <stdlib.h>

int main() {
	float num,num2;
	
	printf("informe um num: \n");
	scanf("%f",&num);
	printf("informe outro num: \n");
	scanf("%f",&num2);
	
	if(num>num2){
		printf("o maior e: %f",num);
	}
	
	if(num2>num){
	printf("o maior e: %f",num2);
	}
	
	if(num==num2){
		printf("sao iguais");
	}		
}
