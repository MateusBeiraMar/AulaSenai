#include <stdio.h>

int main(){
	int i,num,alt,num_baixo,num_alto,alt_baixa=9999,alt_alta;
	
	for(i=1;i<=10;i++){
		scanf("%d%d",&num,&alt);
		
		if(alt>alt_alta){
			alt_alta=alt;
			num_alto=num;
		}
		
		if(alt<alt_baixa){
			alt_baixa=alt;
			num_baixo=num;
		}
	}
	
	printf("num do aluno %d alt %d\n",num_alto,alt_alta);
	printf("num do aluno %d alt %d",num_baixo,alt_baixa);
}
