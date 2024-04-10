#include <stdio.h>
#include <math.h>
#define TAM 2

int main(){
	float mat[TAM][TAM] = {{1,2,3},{4,5,6},{7,8,9}};
	int i,j,soma=0;
	
	for(i=0;i<=TAM;i++){
		for(j=0;j<=TAM;j++){
			soma+=mat[i][j];
		}
	}
	printf("Soma: %d",soma);

}
