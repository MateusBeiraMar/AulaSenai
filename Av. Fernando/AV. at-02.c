#include <stdio.h>

int main(){
	int num,impar=0,par=0;
	
	do{
		scanf("%d",&num);
		if((num%2==0)&&(num>0)){
			printf("Par\n");
			par++;
		}
		else if((num%2!=0)&&(num>0)){
			printf("Impar\n");
			impar++;
		}
	}
	while(num>0);
	
	printf("qtde par: %d\n",par);
	printf("qtde impar: %d\n",impar);
}
