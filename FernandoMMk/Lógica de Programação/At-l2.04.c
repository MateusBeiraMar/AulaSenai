#include <stdio.h>
#include <stdlib.h>

int main() {
	float num,num2;
	
	printf("informe dois num: \n");
	scanf("%f%f",&num,&num2);
	
	if(num==num2){
		printf("Resultado: %f",num*num2);
	}
	else if(num>num2){
		printf("Resultado: %f",num-num2);
	}
	else{
		printf("Resultado: %f",num+num2);
	}
}
