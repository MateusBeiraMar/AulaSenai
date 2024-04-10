#include <stdio.h>

float main() {
	float s, ns;
	printf("informe o salario: \n");
	scanf("%f",&s);
	ns = s + (s*0.25);
	printf("Novo salario: %f.\n",ns);
}
