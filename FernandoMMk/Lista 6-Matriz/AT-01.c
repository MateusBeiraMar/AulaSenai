#include <stdio.h>
#include <math.h>

#define TAM 2

int main(){
	int i,j,maior=0,mat[TAM][TAM];
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			scanf("%d",&mat[i][j]);
			if(mat[i][j] > maior){
				maior=mat[i][j];
			}
		}
		printf("\n");
	}
	printf("\n");
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			mat[i][j] *= maior;
			printf("%d",mat[i][j]);
		}
		printf("\n");
	}
	
}
