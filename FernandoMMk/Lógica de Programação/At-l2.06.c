#include <stdio.h>
#include <stdlib.h>

int main(){
	float base,altura;
	int op;
	
	printf("Tipos de operacao: 0-'perimetro' e 1-'area' \n");
	
	printf("informe a base e altura do retangulo: \n");
	scanf("%f%f",&base,&altura);
	printf("informe a operacao: \n");
	scanf("%d",&op);
	
	if((op<0)||(op>1)){
		printf("opcao invalida");
	}
	else if(op==0){
		printf("Perimetro: %f",2*base+2*altura);
	}
	else if(op==1){
		printf("Area: %f",base*altura);
	}
}
