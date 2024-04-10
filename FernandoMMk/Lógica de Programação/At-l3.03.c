#include <stdio.h>

int main(){
	float n,cont=1;
	
	scanf("%f",&n);
	
	while(n>=1){
		cont=cont*n;
		n--;
	}
	printf("%f",cont);
}
