#include <stdio.h>
#include <math.h>

int main(){
	float num,num2,R,op;
	
	do{
	scanf("%f%f",&num,&num2);
	R=pow(num,num2);
	printf("Resultado: %.2f\n",R);
	
	
	printf("Deseja continuar a operacao ? ");
	scanf("%f",&op);
	}
	while(op==1);
	printf("algoritmo encerrado");
}
