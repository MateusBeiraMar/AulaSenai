Algoritmo "AT-22"

Var
SALARIO : REAL

Inicio
ESCREVA ("INFORME O SALÁRIO: ")
LEIA (SALARIO)
ESCREVAL ()
SE SALARIO<=1903.98 ENTAO
   ESCREVA ("ISENTO")
   SENAO
        SE SALARIO<=2826.65 ENTAO
           ESCREVA ("IMPOSTO À PAGAR: ",SALARIO*0.075)
           SENAO
                SE SALARIO<=3751.05 ENTAO
                   ESCREVA ("IMPOSTO À PAGAR: ",SALARIO*0.15)
                   SENAO
                        SE SALARIO<=4664.68 ENTAO
                           ESCREVA ("IMPOSTO À PAGAR: ",SALARIO*0.225)
                           SENAO
                                SE SALARIO>4664.68 ENTAO
                                   ESCREVA ("IMPOSTO À PAGAR: ",SALARIO*0.275)
                                FIMSE
                        FIMSE
                FIMSE
        FIMSE
FIMSE

Fimalgoritmo