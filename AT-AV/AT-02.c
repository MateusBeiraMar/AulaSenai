#include <stdio.h>
#include <string.h>

int main(){
	char fonte[6] = {"legal"}, destino[6];
	int i, j;
	
	
	for(i=0,j=6;destino[0];i++,j--){
		destino[i] = fonte[j];
	}
	
	printf("%s",destino);
	
}

