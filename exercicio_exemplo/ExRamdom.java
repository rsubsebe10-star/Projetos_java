import java.util.Scanner;
import java.util.Random;



public class ExRamdom {
    public static void main(String[] args) {
        Random numaleatorio = new Random();
        Scanner input = new Scanner(System.in);

        int matrizDeNumeros[][] = new int[10][10];
        
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++ ) {
                System.out.println("insire um numero: ");
                matrizDeNumeros[i][j] = numaleatorio.nextInt(100) + 1;
            }
        }

        for(int j=0; j<10; j++) {
            for(int i=0; i<10; i++) {
                System.out.println(matrizDeNumeros[i][j] + "\t");
            }
        }

        System.out.println();

        System.out.println("ordem inavlida: ");
        for(int i=9; i>= 0; i--) {
            for(int j = 9; j >= 0; j--) {
                System.out.println(matrizDeNumeros[i][j] + "\t");
                
            }
        }
        
        input.close();
        
    }
}
