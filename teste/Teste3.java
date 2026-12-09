import java.util.Scanner;
public class Teste3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Whats ur name gng");
        do {
            String name = input.nextLine();
            if (name.length() < 3) {
                System.out.println("to short");
            }else {
                System.out.println("gOOD");
                break;
            }
        }while(true);
        System.out.println("Whats ur age gng");
        do {
            int age = input.nextInt();
        if (age > 150) {
            System.out.println("to old");
        } else {
            System.out.println("gOOD");
            break;
        }
        }while (true);
        System.out.println("Whats ur salary gng");
        do {
            double salary = input.nextDouble();
         if (salary <= 0 ) {
            System.out.println("broke ah nigga");
        } else {
            System.out.println("gOOD");
            break;
        }
        }while(true);
        System.out.println("Whats ur sex gng");
        do {
            char sex = input.next().charAt(0);
         if (sex != 'f' && sex != 'm') {
            System.out.println("dont exist");
        } else {
            System.out.println("gOOD");
            break;
        }}while(true);
        System.out.println("Whats ur Estado Civil gng");
        do {
            char ec = input.next().charAt(0);
         if (ec != 'c' && ec != 's' && ec != 'v' && ec != 'd') {
            System.out.println("dont exist brah");
        } else {
            System.out.println("gOOD");
            break;
        }}while(true);
        input.close();
    }    
}