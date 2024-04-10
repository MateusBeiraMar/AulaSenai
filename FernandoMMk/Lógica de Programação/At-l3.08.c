#include <stdio.h>
#include <math.h>

int main(){
	int num,num2,i;
	
	scanf("%d%d",&num,&num2);

	for (i=num;i<=num2;i++){
		if(i%2!=0){
		printf("%d ",i);
		i++;
		}	
	}	
}
