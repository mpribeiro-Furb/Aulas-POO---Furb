public class Aluno {
    Pessoa nome;
    double nota;

    public Pessoa getNome() {
        return nome;
    }

    public void setNome(Pessoa nome) {
        this.nome = nome;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota <=10 && nota >= 0){
            this.nota = nota;
        }

    }

    public boolean aprovado(){
        if (nota >= 7){
            return true;
        }

        return false;
    }





}
