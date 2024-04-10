Algoritmo "AT-24"

Var
X,CONT,CONT1,CONT2 : INTEIRO

Inicio
CONT<-0
CONT1<-0
CONT2<-0
ENQUANTO CONT<7 FACA
         ESCREVAL ("DIGITE UM NÚMERO: ")
         LEIA (X)
         CONT<-CONT+1
         SE X>50 ENTAO
            CONT1<-CONT1+1
            SENAO
                 CONT2<-CONT2+1
         FIMSE
FIMENQUANTO
ESCREVAL()
ESCREVA (CONT1," ",CONT2)


Fimalgoritmo