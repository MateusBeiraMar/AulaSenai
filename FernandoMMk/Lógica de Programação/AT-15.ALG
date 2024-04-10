Algoritmo "AT-15"

Var
X,Y,Z : INTEIRO

Inicio
ESCREVA ("DIGITE UM NÚMERO: ")
LEIA (X)
ESCREVA ("DIGITE UM NÚMERO: ")
LEIA (Y)
ESCREVA ("DIGITE UM NÚMERO: ")
LEIA (Z)
ESCREVAL ()

SE (X>Y) E (X>Z) ENTAO
   SE (Y<Z) ENTAO
      ESCREVA (X,Y)
      SENAO
           ESCREVA (X,Z)
      FIMSE
FIMSE

SE (Y>X) E (Y>Z) ENTAO
   SE (X<Z) ENTAO
      ESCREVA (Y,X)
      SENAO
           ESCREVA (Y,Z)
      FIMSE
FIMSE

SE (Z>X) E (Z>Y) ENTAO
   SE (X<Y) ENTAO
      ESCREVA (Z,X)
      SENAO
           ESCREVA (Z,Y)
      FIMSE
FIMSE





Fimalgoritmo