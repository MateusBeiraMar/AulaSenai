#include <stdio.h>

float main() {
	float n, p, n2, p2, n3, p3, media;
	printf("informe a primeira nota: \n");
	scanf("%f",&n);
	printf("informe o primeiro peso: \n");
	scanf("%f",&p);
	printf("informe a segunda nota: \n");
	scanf("%f",&n2);
	printf("informe o segundo peso: \n");
	scanf("%f",&p2);
	printf("informe a terceira nota: \n");
	scanf("%f",&n3);
	printf("informe o terceiro peso: \n");
	scanf("%f",&p3);
	media = (n * p + n2 * p2 + n3 *p3)/(p+p2+p3);
	printf("Media ponderada: %f.\n",media);
	
	
}
