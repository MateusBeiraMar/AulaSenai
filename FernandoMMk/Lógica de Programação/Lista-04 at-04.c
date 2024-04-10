#include <stdio.h>

int main(){
	int v[8],p[8],n[8],i,j=0,k=0;
	
	for(i=0;i<8;i++){
		scanf("%d",&v[i]);
	}
	for(i=0;i<8;i++){
		if(v[i]>0){
			p[j]=v[i];
			j++;
		}
		if(v[i]<0){
			n[k]=v[i];
			k++;
		}
	}
	
	printf("\n");
	
	for(i=0;i<j;i++){
		printf("%d\n",p[i]);
	}
	for(i=0;i<k;i++){
		printf("%d\n",n[i]);
	}
}
