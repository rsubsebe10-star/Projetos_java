import java.util.Scanner;
import java.util.ArrayList;

public class Atividade16_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> convidados = new ArrayList<>();

        System.out.println("Gimme da names and say close when u wanna end the list");
        while (true) { 
            String nigga = input.nextLine();

            if(nigga.equalsIgnoreCase("close")) {
                break;
            }
            
            convidados.add(nigga);
        }

        System.out.println("-----------------The ones inited to the part are-----------------");
        for (String niggas : convidados) {
            System.out.println(niggas);
        }

        input.close();
         
    } 
}
