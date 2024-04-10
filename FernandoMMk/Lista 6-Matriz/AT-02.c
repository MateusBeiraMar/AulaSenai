#include <stdio.h>
#include <math.h>

#define TAM 2

int main(){
	int i,j,x,chave,mat[TAM][TAM];
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			scanf("%d",&mat[i][j]);
		}
		printf("\n");
	}
	
	printf("Insira o valor a ser procurado\n");
	scanf("%d",&x);
	
	for(i=0;i<TAM;i++){
		for(j=0;j<TAM;j++){
			if(mat[i][j]==x){
				chave=1;
				break;
			}
		}
		if(chave==1){
			break;
		}
	}
	
	if(chave==1){
		printf("Chave encontrada na posicao [%d][%d]",i+1,j+1);
	}
	else{
		printf("Chave nao encontrada");
	}
	
}

