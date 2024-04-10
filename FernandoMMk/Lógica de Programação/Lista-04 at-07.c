#include <stdio.h>

int main(){
	int i,menor=9999,maior=0,v[4];
	
	for(i=0;i<5;i++){
		scanf("%d",&v[i]);
		if(v[i]>maior){
			maior=v[i];
		}
		if(v[i]<menor){
			menor=v[i];
		}
	}
	printf("menor: %d\n",menor);
	printf("maior: %d\n",maior);
}
