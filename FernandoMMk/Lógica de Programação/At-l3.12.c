#include <stdio.h>

int main(){
	float num,i,j,soma,fat;
	
	scanf("%f",&num);
	if(num<=0){
		printf("Erro");
	}
	else{
		for(soma=1,i=1;i<=num;i++){
			for(fat=1,j=i;j>=1;j--){
			fat*=j;
			}
			soma+=1/fat;
		}
		printf("Resultado: %f",soma);
	}
}
