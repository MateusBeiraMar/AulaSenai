#include <stdio.h>
#include <math.h>

#define TAM 3

int main(){
	int i,j,mat[TAM][TAM] = {{1,2,3},{4,5,6},{7,8,9}};
	
	/*mat[0][0]=1;
	mat[0][1]=2;
	mat[0][2]=3;
	
	mat[1][0]=4;
	mat[1][1]=5;
	mat[1][2]=6;
	
	mat[2][0]=7;
	mat[2][1]=8;
	mat[2][2]=9;*/
	
	for(j=0;j<TAM;j++){
		for(i=0;i<TAM;i++){
			printf("%d ",mat[j][i]);
		}
		printf("\n");
	}
}
