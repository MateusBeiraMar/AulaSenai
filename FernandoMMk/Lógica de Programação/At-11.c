#include <stdio.h>
#include <math.h>

int main() {
	
	int s,m,h;
	printf("insira o tempo em segundos: \n");
	scanf("%d",&s);
	h=s/3600;
	s= s%3600;
	m=s/60;
	s=s%60;
	printf("Horas: %d.\n",h);
	printf("Minutos: %d.\n",m);
	printf("Segundos: %d.\n",s);
	

}
