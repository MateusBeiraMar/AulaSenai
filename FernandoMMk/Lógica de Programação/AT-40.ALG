Algoritmo "at-40"

Var
nota,somanota,maior,menor,media,mediag : real
n,m,cont,cont1 : inteiro

Inicio
menor<-10
escreva ("qtde de notas: ")
leia (n)
escreva ("qtde de alunos: ")
leia (m)
para cont de 1 ate m faca
     somanota<-0
     para cont1 de 1 ate n faca
          escreva ("nota: ")
          leia (nota)
          somanota<-somanota+nota
     fimpara
     media<-somanota/n
     mediag<-mediag+media
     escreval ("média do aluno: ",media)
     se media>maior entao
        maior<-media
        senao
             se media<menor entao
                menor<-media
             fimse
     fimse
fimpara
escreval ("média da turma",mediag/m)
escreval ("maior média: ",maior)
escreval ("menor média: ",menor)


Fimalgoritmo