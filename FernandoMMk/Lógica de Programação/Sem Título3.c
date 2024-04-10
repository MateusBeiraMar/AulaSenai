#include <stdio.h>
#include <math.h>
#include <conio.h>
#define TAM 2

int main(){
	int mat[TAM][TAM] = {{1,2,3},{4,5,6},{7,8,9}};
	int i,j,soma=0;
	float media;
	
	
	for(i=0;i<=TAM;i++){
		for(j=0;j<=TAM;j++){
			soma+=mat[i][j];
			
		}
	}
	clrscr();
	media=soma/9;
	printf("Soma: %d",soma);
	printf("Media: %f",media);

}
