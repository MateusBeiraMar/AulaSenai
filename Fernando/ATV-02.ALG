Algoritmo "atv-02"

Var
gas,die,lit,tp,total : real

Inicio
gas<-4.9
die<-6.75
leia (tp)
leia (lit)

se (tp=1) e (lit<=20) entao
   total<-gas*lit
   total<-total-total*0.03
   senao
        se (tp=1) e (lit>20) entao
           total<-gas*lit
           total<-total-total*0.05
        fimse
fimse

se (tp=2) e (lit<=30) entao
   total<-die*lit
   total<-total-total*0.04
   senao
        se (tp=2) e (lit>30) entao
           total<-die*lit
           total<-total-total*0.06
        fimse
fimse

se total<=0 entao
   escreva ("informações inválidas")
   senao
        escreva (total)
fimse
Fimalgoritmo