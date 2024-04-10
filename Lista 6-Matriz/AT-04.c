#include <stdio.h>
#include <math.h>

int main(){
	int i,j,aluno=0,prova[10],cont_prova[3]={0,0,0},menor_nota[10],mat[10][3];
	
	for(i=0;i<10;i++){
		menor_nota[i]=9999;
		for(j=0;j<3;j++){
			scanf("%d",&mat[i][j]);
			if(mat[i][j]<menor_nota[i]){
				menor_nota[i]=mat[i][j];
				prova[i]=j+1;
			}
		}
		cont_prova[prova[i]-1]++;
		printf("\n");
	}
	
	for(i=0;i<10;i++){
		aluno++;
		printf("Aluno %d Prova %d\n",aluno,prova[i]);
	}
	printf("\n");
	
	printf("Qtde de alunos com menor nota na prova 1: %d\n",cont_prova[0]);
	printf("Qtde de alunos com menor nota na prova 2: %d\n",cont_prova[1]);
	printf("Qtde de alunos com menor nota na prova 3: %d",cont_prova[2]);
	
}
