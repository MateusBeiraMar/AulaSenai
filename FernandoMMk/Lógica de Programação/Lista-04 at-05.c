#include <stdio.h>

int main(){
	int v[5],i,aux;
	
	for(i=0;i<5;i++){
		scanf("%d",&v[i]);
	}
	if(v[0]>v[1]){
		aux=v[1];
		v[1]=v[0];
		v[0]=aux;
	}
	if(v[0]>v[2]){
		aux=v[2];
		v[2]=v[0];
		v[0]=aux;
	}
	if(v[0]>v[3]){
		aux=v[3];
		v[3]=v[0];
		v[0]=aux;
	}
	if(v[0]>v[4]){
		aux=v[4];
		v[4]=v[0];
		v[0]=aux;
	}
	
	if(v[1]>v[2]){
		aux=v[2];
		v[2]=v[1];
		v[1]=aux;
	}
	if(v[1]>v[3]){
		aux=v[3];
		v[3]=v[1];
		v[1]=aux;
	}
	if(v[1]>v[4]){
		aux=v[4];
		v[4]=v[1];
		v[1]=aux;
	}
	
	if(v[2]>v[3]){
		aux=v[3];
		v[3]=v[2];
		v[2]=aux;
	}
	if(v[2]>v[4]){
		aux=v[4];
		v[4]=v[2];
		v[2]=aux;
	}
	
	if(v[3]>v[4]){
		aux=v[4];
		v[4]=v[3];
		v[3]=aux;
	}
	
	printf("%d %d %d %d %d",v[0],v[1],v[2],v[3],v[4]);
}
