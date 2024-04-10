Algoritmo "ex-02"

Var
cont,cont1 : inteiro
cont2,num : real

Inicio
cont1<-0
repita
      cont2<-0
      para cont de 1 ate 3 faca
           escreval ()
           escreva ("digite um número: ")
           leia (num)
           cont2<-cont2+num
      fimpara
      cont1<-cont1+1
      se cont2/3<4 entao
         escreval ()
         escreva ("N. total: ",cont2,","," Média: ",cont2/3,","," Número do aluno: ",cont1,","," Situação: está reprovado")
         escreval ()
         senao
              se cont2/3>7 entao
                 escreval ()
                 escreva ("N. total: ",cont2,","," Média: ",cont2/3,","," Número do aluno: ",cont1,","," Situação: está aprovado")
                 escreval ()
                 senao
                      escreval ()
                      escreva ("N. total: ",cont2,","," Média: ",cont2/3,","," Número do aluno: ",cont1,","," Situação: está em exame")
                      escreval ()
              fimse
      fimse
ate cont1=3
           

Fimalgoritmo