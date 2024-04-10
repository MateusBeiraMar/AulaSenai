Algoritmo "at-35"

Var
num,num2,num3,num4,troca : inteiro

Inicio
escreva ("digite um num :")
leia (num)
escreva ("digite um num :")
leia (num2)
escreva ("digite um num :")
leia (num3)
escreva ("digite um num :")
leia (num4)

se num>num2 entao
   troca<-num2
   num2<-num
   num<-troca
fimse

se num>num3 entao
   troca<-num3
   num3<-num
   num<-troca
fimse

se num>num4 entao
   troca<-num4
   num4<-num
   num<-troca
fimse

se num2>num3 entao
   troca<-num3
   num3<-num2
   num2<-troca
fimse

se num2>num4 entao
   troca<-num4
   num4<-num2
   num2<-troca
fimse

se num3>num4 entao
   troca<-num4
   num4<-num3
   num3<-troca
fimse

escreva (num,num2,num3,num4)


Fimalgoritmo