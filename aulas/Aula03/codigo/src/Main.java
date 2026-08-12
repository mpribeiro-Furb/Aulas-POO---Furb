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
        p1.nome = "Ana";
        p1.altura = 1.68;
        p1.idade = 21;

        //Pessoa 2
        p1.nome = "Pedro";
        p1.altura = 1.82;
        p1.idade = 17;

        //Pessoa 3
        p1.nome = "João";
        p1.altura = 1.90;
        p1.idade = 53;

        /*Maior de idade pessoa 1
        if (p1.maiorDeIdade()){
            System.out.println("Maior de Idade");
        } else {
            System.out.println("Menor de idade");
        }
         */
    }


}
