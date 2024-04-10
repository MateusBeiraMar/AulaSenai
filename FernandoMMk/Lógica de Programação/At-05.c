#include <stdio.h>

float main() {
	
	float s, p, ns;
	printf("informe o salario: \n");
	scanf("%f",&s);
	printf("informe o percentual: \n");
	scanf("%f",&p);
	p = p/100;
	ns = s + s*p;
	printf("Valor do aumento: %f.\n",s*p);
	printf("Novo salario: %f.\n",ns);
		
}
