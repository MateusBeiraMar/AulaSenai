#include <stdio.h>
#include <math.h>

int main(){
	int i,j,soma[3]={0,0,0},mat[3][5];
	
	for(i=0;i<3;i++){
		for(j=0;j<5;j++){
			scanf("%d",&mat[i][j]);
			soma[i]+=mat[i][j];
		}
		printf("\n");
	}
	
	for(i=0;i<3;i++){
		for(j=0;j<5;j++){
			mat[i][j]*=soma[i];
			printf("%d ",mat[i][j]);
		}
		printf("\n");
	}
	
}
