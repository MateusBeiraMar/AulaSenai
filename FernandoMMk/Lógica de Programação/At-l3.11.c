#include <stdio.h>

int main(){
	int i,num;
	
	for(i=1,num=0;i<=10;num++){
		printf("%d X %d = %d\n",i,num,i*num);
		if(num==10){
			i++;
			num=0;
		}
	}
}
