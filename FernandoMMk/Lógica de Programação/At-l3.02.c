#include <stdio.h>

int main() {
	float a,b;
	
	scanf("%f%f",&a,&b);
	a=a+1;
	
	do{
		printf("%f ",a);
		a++;
	}
	while(a<b);
}
