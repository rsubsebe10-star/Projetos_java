import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Gimme a grade between 0-10");
        
        while(true){
            int grade = input.nextInt();
            if (grade > 10) {
                System.out.println("Error");
            input.nextInt();
        } else {
                System.out.println("Gooddd");
            break;
        }
        }

        input.close();
        
        }
       
    }
