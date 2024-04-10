Algoritmo "at-33"

Var
c,c1,c2,c3,c4,nulo,branco : inteiro

Inicio
enquanto c>=0 faca
         escreval ("escolha o candidato 1,2,3,4/5=voto nulo/6=voto em branco: ")
         leia (c)
         se c<0 entao
            escreval ("erro")
            senao
                 se c=1 entao
                    c1<-c1+1
                    senao
                         se c=2 entao
                            c2<-c2+1
                            senao
                                 se c=3 entao
                                    c3<-c3+1
                                    senao
                                         se c=4 entao
                                            c4<-c4+1
                                            senao
                                                 se c=5 entao
                                                    nulo<-nulo+1
                                                    senao
                                                         se c=6 entao
                                                            branco<-branco+1
                                                         fimse
                                                 fimse
                                         fimse
                                 fimse
                         fimse
                 fimse
         fimse
fimenquanto

escreval ("candidato 1: ",c1)
escreval ("candidato 2: ",c2)
escreval ("candidato 3: ",c3)
escreval ("candidato 4: ",c4)
escreval ("votos em nulo: ",nulo)
escreval ("votos em branco: ",branco)
               


Fimalgoritmo