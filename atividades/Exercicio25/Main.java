import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Insire ano atual");
        int AnoAtual = input.nextInt();
        
        System.out.println("Insira ano nascimento");
        int AnoNascimento = input.nextInt();
        
        CalculoIdade ash = new CalculoIdade(AnoAtual , AnoNascimento);
        
        int idade = ash.CalculoIdade();

        System.out.println(idade);


        input.close();
    }
}
