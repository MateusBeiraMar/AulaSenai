#include <stdio.h>

float main() {
	float sb, sr;
	printf("insira o salario: ");
	scanf("%f",&sb);
	sr=sb+(sb*0.05)-(sb*0.07);
	printf("salario a receber: %f",sr);
	 
}
