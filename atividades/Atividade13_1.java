import java.util.Scanner;

public class Atividade13_1 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("First number nigga");
        double num1 = inp.nextDouble();

        System.out.println("Second number gng");
        double num2 = inp.nextDouble();

        System.out.println("Select the operation twin (+ , - , / , *)");
        char operacao = inp.next().charAt(0);

        double resultado;

        switch (operacao) {

            case '+' : 
                resultado = num1 + num2;
                break;

            case '-' : 
                resultado = num1 - num2;
                break;

            case '*' : 
                resultado = num1 * num2;
                break;

            case '/' : 
            if (num2 != 0) {
                resultado = num1 / num2;
             } else {
                System.out.println("Erro bru");
                inp.close();
                return;
             }
             break;
             default:
                System.out.println("Invalid gng");
                inp.close();
                return;

        }
        
        System.out.println(resultado);

        inp.close();

    }
    
}
