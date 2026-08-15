public class Pessoa {
    private String nome;
    private int idade;
    private double altura;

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
        if (idade > 0){
            this.idade = idade;
            return;
        }
        System.err.println("Idade Invalida");


    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public boolean maiorDeIdade(){
        if(idade >= 18){
            return true;
        }
        return false;
    }

    public String nomeIdade(){
        return "Nome: "+nome+"\n"+"Idade: "+idade;
    }

    public void AumentaAnoUmIdade(){
        idade++;
    }




    @Override
    public String toString() {
        return super.toString();
    }
}
