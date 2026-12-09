import java.util.Scanner;
public class Teste2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Gimme ur user");
        String user = input.nextLine();
        System.out.println("Now gimme password");
        
        while(true){
            String pass = input.nextLine();

            if (pass.equals(user)){
                System.out.println("Error Password is similar to the user , beep boop");
            } else {
                System.out.println("Nice password");
                break;
            }
            
            input.close();
        }

       
    }
}
