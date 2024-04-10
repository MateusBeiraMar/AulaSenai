#include <stdio.h>
#include <string.h>

int main(){
	int i,palavra=0,carac=0;
	char N[100];
	
	fgets(N,sizeof(N),stdin);
	
	for(i=0;N[i]!='\0';i++){
		if(N[i]!=' ' && N[i]!='\n'){
			carac=1;
		}
		else if((N[i]==' ' || N[i]=='\n') && carac==1){
			palavra++;
			carac=0;
		}
	}
	if(carac==1){
    	palavra++;
	}
	
	printf("%d",palavra);
}

