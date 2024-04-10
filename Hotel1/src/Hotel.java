public class Hotel {
    private String[] quartos;
    private int ocupados;

    public Hotel(int qtde){
        this.quartos = new String[qtde];
        this.ocupados = 0;
    }

    public int getVagos(){
        return quartos.length - ocupados;

    }

    public int registrar(String Cliente){
        if (ocupados == quartos.length){
            return -1;
        }else{
            quartos[ocupados] = Cliente;
            ocupados++;
            return ocupados--;
        }
    }

    public void listar(){
        for (int i=0; i < ocupados; i++){
            System.out.printf("Quarto %d - Hóspedes %s\n",i, quartos[i]);
        }
    }
}
