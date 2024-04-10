#include <stdio.h>
#include <math.h>

int main() {
	
	int v;
	printf("informe o valor a sacar: ");
	scanf("%d",&v);
	printf("notas de 100: %d.\n",v/100);
	v=v%100;
	printf("notas de 50: %d.\n",v/50);
	v=v%50;
	printf("notas de 20: %d.\n",v/20);
	v=v%20;
	printf("notas de 10: %d.\n",v/10);
	v=v%10;
	printf("notas de 5: %d.\n",v/5);
	v=v%5;
	printf("notas de 2: %d.\n",v/2);
	
}
