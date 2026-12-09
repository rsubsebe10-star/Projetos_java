import java.util.Scanner;

public class Atividade5_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" gimme the day in the weeks: ");
        int numero = scanner.nextInt();

        switch (numero) {
            case 1: System.out.println("Segunda ig bro");
            break;
            case 2: System.out.println("Terca ig bro");
            break;
            case 3: System.out.println("Wednesday ig bro");
            break;
            case 4: System.out.println("Thurday? ig bro");
            break;
            case 5: System.out.println("Fkin fdriday nga");
            break;
            case 6: System.out.println("Saturday ig bro");
            break;
            case 7: System.out.println("Sunday ig bro");
            break;
            default:System.out.println("Invalid nigga");

        }

        scanner.close();

    }
}
