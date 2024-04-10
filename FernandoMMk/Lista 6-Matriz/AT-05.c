#include <stdio.h>
#include <math.h>

#define TAM 5

int main(){
	int i,j,mat[TAM][TAM],mat2[TAM][TAM];
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			scanf("%d",&mat[i][j]);
		}
		printf("\n");
	}
	printf("\n");
	
	printf("Matriz num 1\n\n");
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			printf("%d ",mat[i][j]);
		}
		printf("\n");
	}
	printf("\n");
	
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			scanf("%d",&mat2[i][j]);
		}
		printf("\n");
	}
	printf("\n");
	
	printf("Matriz num 2\n\n");
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			printf("%d ",mat2[i][j]);
		}
		printf("\n");
	}
	printf("\n");
	
	printf("Matriz resultante\n\n");
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			mat[i][j]+=mat2[i][j];
			printf("%d ",mat[i][j]);
		}
		printf("\n");
	}
	
	
}
