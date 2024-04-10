Algoritmo "AT-43"

Var
num,num2,resultado : real
op : inteiro

Inicio
num<-1
num2<-1
leia (num)
leia (num2)
enquanto (num<>0) e (num2<>0) faca
         escreva ("1-soma,2-produto,3-divisão,4-potência: ")
         leia (op)
         se op=1 entao
            resultado<-num+num2
            senao
                 se op=2 entao
                    resultado<-num*num2
                    senao
                         se op=3 entao
                            resultado<-num/num2
                            senao
                                 se op=4 entao
                                    resultado<-num^num2
                                 fimse
                         fimse
                 fimse
         fimse
         escreval (resultado)
         leia (num)
         leia (num2)
fimenquanto

Fimalgoritmo