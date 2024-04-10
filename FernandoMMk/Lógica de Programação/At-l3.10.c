#include <stdio.h>

int main(){
	int num,i,cont=0;
	
	scanf("%d",&num);
	if(num<0){
		printf("Erro");
	}
	else{
		for(i=2;i<num;i++){
			if(num%i==0){
				cont=cont+1;
			}
		}
	}
	
	if(cont>0){
		printf("nao e primo");
	}
	else{
		printf("e primo");
	}
}
