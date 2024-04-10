Algoritmo "AT-18"

Var
LADO1,LADO2,LADO3 : REAL

Inicio
ESCREVA ("DIGITE O LADO 1: ")
LEIA (LADO1)
ESCREVA ("DIGITE O LADO 2: ")
LEIA (LADO2)
ESCREVA ("DIGITE O LADO 3: ")
LEIA (LADO3)

SE (LADO1<=0) E (LADO2<=0) E (LADO3<=0) ENTAO
   ESCREVA ("ERRO")
   SENAO
        SE (LADO3=LADO1+LADO2) OU (LADO2=LADO1+LADO3) OU (LADO1=LADO2+LADO3) ENTAO
        ESCREVA ("ERRO")
                SENAO
                     SE (LADO1=LADO2) E (LADO2=LADO3) ENTAO
                        ESCREVA ("EQUILÁTERO")
                        SENAO
                             SE (LADO1=LADO2) OU (LADO2=LADO3) OU (LADO1=LADO3) ENTAO
                                ESCREVA ("ISÓSCELES")
                                SENAO
                                     ESCREVA ("ESCALENO")
                             FIMSE
                     FIMSE
        FIMSE
FIMSE





Fimalgoritmo