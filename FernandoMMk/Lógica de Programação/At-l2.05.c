#include <stdio.h>
#include <stdlib.h>

int main(){
	float num,num2;
	int op;
	
	printf("insira num: \n");
	scanf("%f%f",&num,&num2);
	
	if((num<0)||(num2<0)){
		printf("Erro ");
	}
	else {
		printf("informe a operacao: (1-'+',2-'-',3-'*',4-'/') \n");
		scanf("%d",&op);
	}

	if((op<1)||(op>4)){
		printf("Operacao invalida");
	}
	else{
		switch(op){
			case 1:
				printf("Resultado: %f",num+num2);
			break;
			case 2:
				printf("Resultado: %f",num-num2);
			break;
			case 3:
				printf("Resultado: %f",num*num2);
			break;
			case 4:
				printf("Resultado: %f",num/num2);
			break;
			
		}
	}
	






}
