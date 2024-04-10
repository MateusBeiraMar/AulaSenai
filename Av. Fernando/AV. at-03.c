#include <stdio.h>

int main(){
	int num,num2,num3,num4,aux;
	
	scanf("%d",&num);
	scanf("%d",&num2);
	scanf("%d",&num3);
	scanf("%d",&num4);
	
	if(num>num2){
		aux=num2;
		num2=num;
		num=aux;
	}
	if(num>num3){
		aux=num3;
		num3=num;
		num=aux;
	}
	if(num>num4){
		aux=num4;
		num4=num;
		num=aux;
	}
	
	if(num2>num3){
		aux=num3;
		num3=num2;
		num2=aux;
	}
	if(num2>num4){
		aux=num4;
		num4=num2;
		num2=aux;
	}
	
	if(num3>num4){
		aux=num4;
		num4=num3;
		num3=aux;
	}
	
	printf("%d %d %d %d",num,num2,num3,num4);
	
	
	
	
	
	
	
	
	
	
}
