#include <stdio.h>
#include <string.h>
#include <locale.h>

int main(){
	setlocale(LC_ALL,"Portuguese");
	char S1[50],S2[50],E[1],result[100];
	
	gets(S1);
	gets(S2);
	
	strcpy(result,S1);
	strcat(result," ");
	strcat(result,S2);
	
	puts(result);
	
}
