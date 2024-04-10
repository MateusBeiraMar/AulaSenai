#include <stdio.h>
#include <string.h>

int main(){
	int i,cont=0;
	
	char N[100];
	gets(N);
	
	for(i=0;N[i]!='\0';i++){
		cont++;
	}
	
	printf("%d",cont);
	
}
