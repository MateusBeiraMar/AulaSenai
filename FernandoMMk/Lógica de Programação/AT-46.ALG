Algoritmo "at-46"

Var
nome : caracter
salh,ht,sall,salb : real

Inicio
escreva ("nome: ")
leia (nome)
escreva ("informe quanto vc ganha por h: ")
leia (salh)
escreva ("informe a qtde de h de trabalho: ")
leia (ht)
salb<-salh*ht
sall<-salb-salb*0.095
escreva ("salário líquido: ",sall)
Fimalgoritmo