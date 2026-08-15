public class Carro {
    Pessoa dono;
    String modelo;
    String cor;
    int ano;
    double quilometragem;
    boolean ligado;
    Motor motor;


    public void desligarCarro(){
        if (ligado){
            ligado = false;
            return;
        }
        System.out.println("Carro já está ligado");
    }
    public void ligarCarro(){
        if (!ligado){
            ligado = true;
            return;
        }
        System.out.println("Carro já está Desligado");
    }

    public String getTipoCombustivel(){
        return motor.combustivel;
    }

    public String descricao(){
        return "Dono: "+dono.getNome()+"\n"+"Modelo Carro: "+modelo+"\n"+"Potencia: "+motor.potencia;
    }

    @Override
    public String toString() {
        return "Carro{" +
                "dono=" + dono +
                ", modelo='" + modelo + '\'' +
                ", cor='" + cor + '\'' +
                ", ano=" + ano +
                ", quilometragem=" + quilometragem +
                ", ligado=" + ligado +
                ", motor=" + motor +
                '}';
    }
}
