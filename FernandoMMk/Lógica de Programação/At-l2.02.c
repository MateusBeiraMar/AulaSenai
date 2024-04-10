#include <stdio.h>
#include <stdlib.h>

int main() {
	float num,num2,num3;
	
	printf("informe tres num: \n");
	scanf("%f%f%f",&num,&num2,&num3);
	
	if((num==num2) || (num==num3)){
		printf("num invalidos");
	}
	else if((num>num2) && (num>num3)){
		printf("satisfeito");
	}
	else{
		printf("Erro");
	}
}
