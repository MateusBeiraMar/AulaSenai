#include <stdio.h>

int main(){
	//int v[5];
	float s;
	
	/*v[0]=50;
	v[1]=40;
	v[2]=30;
	v[3]=20;
	v[4]=10;
	
	s = (v[0]+v[1]+v[2]+v[3]+v[4]);
	
	printf("Resultado: %f",s);*/
	
	/*int i,v[5] = {10,20,30,40,50};
	
	for(i=0,s=0;i<5;i++){
		s+=v[i];
	}
	
	printf("Resultado: %f",s);*/
	
	int i,v[5];
	
	for(i=0,s=0;i<5;i++){
		scanf("%d",&v[i]);
		s+=v[i];
	}
	
	printf("Resultado: %f",s);
	
}
