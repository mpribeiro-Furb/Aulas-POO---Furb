public class Pessoa {
    String nome;
    int idade;
    double altura;

     boolean maiorDeIdade(){
        if(idade >= 18){
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
