#include <stdio.h>

int main(){
	float m,m1,cont;
	
	m=140;
	m1=145;
	
	while(m1>=m){
		m=m+2.1;
		m1=m1+1.1;
		cont=cont+1;
	}
	printf("Charlinho: %.2f ",m/100);
	printf("Irmao de Charlinho: %.2f ",m1/100);
	printf("Anos: %.1f ",cont);
}
