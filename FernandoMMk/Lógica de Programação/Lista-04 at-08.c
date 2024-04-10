#include <stdio.h>
#define TAM 2

int main(){
	int par=0,impar=0,v[TAM],i;

	
	for(i=0;i<TAM;i++){
		scanf("%d",&v[i]);
		
		if(v[i]%2==0){
			par++;
		}
		else{
			impar++;
		}
	}
	printf("Par: %d\n",par);
	printf("Impar: %d\n",impar);
}
