import java.sql.ResultSet;

public class Pessoa {
    private int id;
    private String nome;
    private int idade;
    private float peso;
    private float altura;
    private double salario;

    public Pessoa(){

    }public Pessoa(ResultSet Rs){
        try{
            this.id = Rs.getInt("id");
            this.nome = Rs.getString("nome");
            this.idade = Rs.getInt("idade");
            this.peso = Rs.getFloat("peso");
            this.altura = Rs.getFloat("altura");
            this.salario = Rs.getDouble("salario");
        }catch(Exception e){
            System.out.println("Algum erro deu kkkk");
        }
    }

    @Override
    public String toString() {
        return id+" "+nome+" "+idade+" "+peso+" "+altura+" "+salario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}

