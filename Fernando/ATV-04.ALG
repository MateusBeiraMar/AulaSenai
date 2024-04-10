Algoritmo "atv-04"

Var
idade,jovens,adultos,idosos : inteiro

Inicio
idade<-1
enquanto idade>0 faca
         escreva ("informe idade: ")
         leia (idade)
         se idade<=0 entao
            escreval ("erro")
            senao
                 se idade<=18 entao
                    jovens<-jovens+1
                    senao
                         se idade<=50 entao
                            adultos<-adultos+1
                            senao
                                 idosos<-idosos+1
                         fimse
                 fimse
         fimse
fimenquanto
escreva ("jovens: ",jovens," adultos: ",adultos," idosos: ",idosos)


Fimalgoritmo