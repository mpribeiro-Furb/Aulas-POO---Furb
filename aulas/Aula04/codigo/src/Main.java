public class Main {


    public static void main(String[] args) {

        Pessoa p1 = new Pessoa();
        Pessoa p2 = new Pessoa();
        Pessoa p3 = new Pessoa();

        Produto pr1 = new Produto();
        Produto pr2 = new Produto();

        Livro l1 = new Livro();

        Fabricante fab1 = new Fabricante();

        Carro car1 = new Carro();

        //setCarro

        // set Fabricante
        fab1.nome = "Dell";
        fab1.pais = "Brasil";
        //-----

        //set Produto
        pr1.comprador = p1;
        pr1.fabricante = fab1;
        pr1.nome = "Mouse";
        pr1.preco = 150.0;

        pr2.comprador = p2;
        pr2.fabricante = fab1;
        pr2.nome = "teclado";
        pr2.preco = 399.90;
        // -------


        // set Livro
        l1.anoPubli = "08/02/2008";
        l1.titulo = "Clean Code";
        l1.numeroPaginas = 464;
        l1.autor = p1;
        l1.paginaAtual = 54;
        //------------


        //set Pessoa
        // Pessoa 1
        p1.setNome("Ana");
        p1.setAltura(1.68);
        p1.setIdade(21);

        //Pessoa 2
        p2.setNome("Pedro");
        p2.setAltura(1.82);
        p2.setIdade(52);

        //Pessoa 3
        p3.setNome("João");
        p3.setAltura(1.82);
        p3.setIdade(63);

        System.out.println(p1.nomeIdade());
        p1.AumentaAnoUmIdade();
        System.out.println(p1.nomeIdade());

        Carro car = new Carro();
        Motor motor = new Motor();

        motor.cilindrada = 1000.0;
        motor.combustivel = "Gasolina";
        motor.potencia = 2000;

        car.ligado = false;
        car.ano = 2023;
        car.cor = "Preto";
        car.motor = motor;
        car.modelo = "HB20";
        car.dono = p1;

        System.out.println(car.toString());
        car.ligarCarro();
        System.out.println(car.toString());
        car.desligarCarro();
        System.out.println(car.toString());

        System.out.println(car.getTipoCombustivel());
        System.out.println(car.descricao());




    }


}
