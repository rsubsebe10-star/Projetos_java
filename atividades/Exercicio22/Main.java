import java.util.Scanner;

public class Main {
    //Metodo mensagem de Boas Vindas
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        JanelaRestaurante jr1 = new JanelaRestaurante();
        jr1.criarJanela();

        //Pedir o nome
        System.out.println("Digite seu nome: ");
        String nome = teclado.nextLine();

        //Pedir a idade
        System.out.println("Insira a Idade: ");
        int idade = teclado.nextInt();

        Mensagem mensagem = new Mensagem(nome);
        
        mensagem.mensagemBoasVindas();

        Menu menu = new Menu(idade);
        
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

        Encomendas enc1 = new Encomendas();
        
        enc1.adicionarProduto(b2.getPreco(), 2);
        enc1.adicionarProduto(p1.getPreco(), 3);
        enc1.adicionarProduto(peixe1.getPreco(), 2);
        enc1.adicionarProduto(s1.getPreco(), 2);
        enc1.adicionarProduto(b1.getPreco(), 1);
        
        enc1.mostrarResumo();

        menu.menuAdulto(teclado, mensagem);
        teclado.close();
    }
}
