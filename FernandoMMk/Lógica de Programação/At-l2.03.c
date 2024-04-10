#include <stdio.h>
#include <stdlib.h>
#include <math.h>

int main() {
	int num;
	
	printf("informe um num: \n");
	scanf("%d",&num);
	
	if(num%2==0){
		printf("Par");
	}
	else{
		printf("Impar");
	}
}
