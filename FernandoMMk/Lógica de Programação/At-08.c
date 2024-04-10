#include <stdio.h>

double main() {
	
	double v,t;
	printf("informe o valor: \n");
	scanf("%lf",&v);
	printf("informe a taxa: \n");
	scanf("%lf",&t);
	t=t/100;
	printf("rendimento: %lf.\n",v*t);
	printf("valor total: %lf",v+v*t);
	
}
