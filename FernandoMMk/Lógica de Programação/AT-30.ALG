Algoritmo "at-30"

Var
num,cont : inteiro
resultado : real
Inicio
resultado<-1
escreva ("digite um num: ")
leia (num)
se num<0 entao
   escreva ("erro")
   senao
        para cont de 2 ate num faca
             resultado<- resultado+1/cont
        fimpara
fimse
escreval ()
escreva ("resultado: ",resultado)
        

Fimalgoritmo