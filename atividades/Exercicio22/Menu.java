import java.util.Scanner;

public class Menu {

    //Construtor
    private int idade;

    public Menu(int idade) {
        this.idade = idade;
    }

    
    
    //Metodo mostrar menu
    public void mostrarMenu() {

        System.out.println(" == Menu == ");
        System.out.println("1 - Entradas");
        System.out.println("2 - Prato Carne");
        System.out.println("3 - Prato Peixe");
        System.out.println("4 - Sobremesa");
        System.out.println("5 - Bebidas");
        System.out.println("6 - Sair");
        System.out.println("---------------------------");

    }
    public void mostrarMenuBebidas() {

        System.out.println("5 - Carta de vinhos");

    }
    public void adicionarProduto(Scanner input , Encomendas encomendas , double preco) {
        System.out.println("Quantidade");
        int quantidade = input.nextInt();
    }
    public void menuAdulto(Scanner teclado, Mensagem mensagem) {
        
        Entrada e1 = new Entrada("Sopa", 2.50);
        Entrada e2 = new Entrada("Cesto de Pao", 1.50);
        Entrada e3 = new Entrada("Salada", 3.50);

        PratoCarne p1 = new PratoCarne("Carne de Porco à Alentejana", 20, "Batatas Fritas");
        PratoCarne p2 = new PratoCarne("Francesinha", 20, "Coca-Cola 0");
        PratoCarne p3 = new PratoCarne("Bife com Batatas Fritas", 20, "Batatas Fritas");

        PratoPeixe peixe1 = new PratoPeixe("Bacalhau à Brás", 20, "Bacalhau");
        PratoPeixe peixe2 = new PratoPeixe("Sardinhas Assadas na Brasa", 20, "Sardinha");
        PratoPeixe peixe3 = new PratoPeixe("Arroz de Marisco", 20, "Marisco");


        Sobremesa s1 = new Sobremesa("Gelado de Chocolate ", 5.50, true);
        Sobremesa s2 = new Sobremesa("Batata Lays", 2.50, false);
        Sobremesa s3 = new Sobremesa("Mousse de Chocolate", 5.50, true);

        Bebida b1 = new Bebida("Coca-Cola", 2.50, false);
        Bebida b2 = new Bebida("Vinho Tinto", 8.00, true);
        Bebida b3 = new Bebida("Agua", 300.00, true);

        int opcao;
        do {
            mostrarMenu();
            System.out.print("Escolha uma opcao: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    mostrarEntradas(e1);
                    mostrarEntradas(e2);
                    mostrarEntradas(e3);
                    break;
                case 2:
                    mostrarPratoCarne(p1);
                    mostrarPratoCarne(p2);
                    mostrarPratoCarne(p3);
                    break;
                case 3:
                    mostrarPratoPeixe(peixe1);
                    mostrarPratoPeixe(peixe2);
                    mostrarPratoPeixe(peixe3);
                    break;
                case 4:
                    mostrarSobremesa(s1);
                    mostrarSobremesa(s2);
                    mostrarSobremesa(s3);
                    break;
                case 5:
                    mostrarBebidas(b1);
                    mostrarBebidas(b2);
                    mostrarBebidas(b3);
                    break;
                case 6:
                    System.out.println("A sair do menu...");
                    mensagem.mensagemdespedida();
                    break;
                default:
                    mensagem.mostrarerro();
            }
        } while (opcao != 6);
    }

    //Criar Metodo Mostrar Entradas
    public void mostrarEntradas(Entrada entrada) {
        System.out.println("---------Entradas--------");   
        entrada.mostrarDetalhes();
    }
    //Criar Metodo Mostrar Prato Carne
    public void mostrarPratoCarne(PratoCarne carne) {
        System.out.println("---------Prato Carne--------");
        carne.mostrarDetalhes();
    }
    //Criar Metodo Mostrar Prato Peixe
    public void mostrarPratoPeixe(PratoPeixe peixe) {
        System.out.println("---------Prato Peixe--------");
        peixe.mostrarDetalhes();
    }
    
    //Criar Metodo Mostrar Sobremesa
    public void mostrarSobremesa(Sobremesa sobremesa) {
        System.out.println("--------Sobremesa------------");
        sobremesa.mostrarDetalhes();
    }

    //Criar Metodo Mostrar Bebidas
    public void mostrarBebidas(Bebida bebidas) {
        // Nao mostrar bebidas alcoolicas para menores de 18 anos
        System.out.println("---------- Bebida ----------");
         if (bebidas.isAlcoolica() && idade < 18) {
            System.out.println("Bebidas indisponiveis para menores de 18 anos");

        } else {
            bebidas.mostrarDetalhes();
        }
        
    }
        
}

