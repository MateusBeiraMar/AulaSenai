#include <stdio.h>
#include <stdlib.h>

int main() {
	float n,n2,n3,aux;
	
	printf("informe tres num: \n");
	scanf("%f%f%f",&n,&n2,&n3);
	
	if(n>n2){
		aux=n2;
		n2=n;
		n=aux;
	}
	if(n>n3){
		aux=n3;
		n3=n;
		n=aux;
	}
	if(n2>n3){
		aux=n3;
		n3=n2;
		n2=aux;
	}
	
	printf("%f %f %f",n,n2,n3);
}
