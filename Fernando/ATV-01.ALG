Algoritmo "atv-01"

Var
n,n2,n3,cont1 : real
Inicio
leia (n)
se (n<0) ou (n>10) entao
   escreval ("erro")
   senao
        leia (n2)
        se (n2<0) ou (n2>10) entao
           escreval ("erro")
           senao
                leia (n3)
                se (n3<0) ou (n3>10) entao
                   escreval ("erro")
                   senao
                        cont1<-(n+n2+n3)/3
                        se cont1>=9 entao
                           escreva ("média: ",cont1," A")
                           senao
                                se cont1>=7.5 entao
                                   escreva ("média: ",cont1," B")
                                   senao
                                        se cont1>=6 entao
                                           escreva ("média: ",cont1," C")
                                           senao
                                                se cont1>=4 entao
                                                   escreva ("média: ",cont1," D")
                                                   senao
                                                        escreva ("média: ",cont1," E")
                                                fimse
                                        fimse
                                fimse
                        fimse
                fimse
        fimse
fimse


Fimalgoritmo