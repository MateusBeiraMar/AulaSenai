#include <stdio.h>

int main(){
	int i,v[10];
	float soma=0;
	
	for(i=0;i<10;i++){
		scanf("%d",&v[i]);
		soma+=v[i];
	}
	printf("Soma: %f\n",soma);
	printf("Media: %f",soma/i);
}
