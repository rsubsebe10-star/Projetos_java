import java.util.Scanner;

public class ExMatriz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int matrizDeNumeros[][] = new int[2][3];

        for(int  i = 0; i<2; i++); {
            for(int j = 0; j<3; j++){
                System.out.println("");
                matrizDeNumeros[i][j] = input.nextInt();
                

            }
        }
    }
}

