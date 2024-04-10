#include <stdio.h>

int main(){
	float sal,salt=0,numh=0,numf,numft=0,maiorsal=0,p100=0,p;
	
	do{
		printf("Informe o salario:\n");
		scanf("%f",&sal);
		if(sal<0){
			printf("Erro\n");
		}
		else{
			if(sal<=100){
				p100++;
			}
			if(sal>maiorsal){
				maiorsal=sal;
			}
			printf("Informe o num de filhos:\n");
			scanf("%f",&numf);
			numh++;
			salt+=sal;
			numft+=numf;
		}
		
	}while(sal>=1);
	
	p=(p100/numh)*100;
	printf("media do sal: %f\n",salt/numh);
	printf("media do filhos: %f\n",numft/numh);
	printf("maior salario: %f\n",maiorsal);
	printf("percentual de pessoas com salario menor de 100: %.2f\n",p);
	
	
}
