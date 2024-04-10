#include <stdio.h>

float main() {
	float s;
	printf("informe o salario: ");
	scanf("%f",&s);
	s=s+600-(s*0.1);
	printf("salario a receber: %f",s);
}
