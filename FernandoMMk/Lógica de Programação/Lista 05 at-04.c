#include <stdio.h>
#include <string.h>

int main(){
	int i,palavra;
	char N[100];
	
	gets(N);
	
	if(N[0]!=('\0')||(' ')){
		for(i=0;N[i]!='\0';i++){
			if(N[i]==(' ') && N[i+1]!=(' ') || ('\0')){
				palavra++;
			}
		}
	}
	else{
		palavra=0;
	}
	
	printf("%d",palavra);
}
