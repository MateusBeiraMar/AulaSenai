#include <stdio.h>

float conversao(float x){
	int i;
	float y[3];
	y[0]=4.89;
	y[1]=5.25;
	y[2]=6.03;
	
	for(i=0;i<3;i++){
		printf("%.2f\n",x*y[i]);
	}
}

int main(){
	float qtde_dinheiro;
	
	scanf("%f",&qtde_dinheiro);
	conversao(qtde_dinheiro);
}
