#include <stdio.h>

double main() {
	double n,n2,n3,media;
	printf("informe 3 notas: \n");
	scanf("%lf",&n);
	scanf("%lf",&n2);
	scanf("%lf",&n3);
	media = (n + n2 + n3)/3;
	printf("Resultado da media: %f.\n",media);
}
