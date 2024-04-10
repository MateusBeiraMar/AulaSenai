#include <stdio.h>
#include <math.h>

#define TAM 3

int main(){
	int i,j;
	int mat[TAM][TAM];
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			mat[i][j] = i*i+j;
			printf("%d ",mat[i][j]);
		}
		printf("\n");
	}
	
	
}
