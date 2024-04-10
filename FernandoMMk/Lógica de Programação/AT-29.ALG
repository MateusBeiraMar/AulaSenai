Algoritmo "at-29"

Var
cont,cont1 : inteiro
num : real

Inicio
cont1<-0
para cont de 1 ate 5 faca
     escreval ()
     escreva ("digite um num: ")
     leia (num)
     se num<0 entao
        escreva ("esse num é negativo")
        escreval ()
        cont1<-cont1+1
        senao
             escreva ("esse  num é positivo")
             escreval ()
     fimse
fimpara
escreval ()
se cont1>0 entao
   escreva ("qtde de num negativos: ",cont1)
   senao
        escreva ("não há num negativos")
fimse

Fimalgoritmo