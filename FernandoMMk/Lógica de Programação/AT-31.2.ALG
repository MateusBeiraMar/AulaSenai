Algoritmo "at-31.2"

Var
conthab,numf : inteiro
sal,msal,mnumf,maiorsal,cont1,cont2 : real

Inicio
enquanto (sal>=0) e (numf>=0) faca
         escreval ("informe o salário: ")
         leia (sal)
         se sal<0 entao
            escreval ("erro")
            senao
                 escreval ("informe o num de filhos: ")
                 leia (numf)
                 se numf<0 entao
                    escreval ("erro")
                    senao
                         msal<-msal+sal
                         mnumf<-mnumf+numf
                         conthab<-conthab+1
                         se sal>maiorsal entao
                            maiorsal<-sal
                         fimse
                 fimse
         fimse
fimenquanto

escreval ("média do salário da população: ",msal/conthab)
escreval ("média do num de filhos: ",mnumf/conthab)
escreval ("maior salário: ",maiorsal)
escreva ("percentual de pessoas com salário menor que R$100: ",)

Fimalgoritmo