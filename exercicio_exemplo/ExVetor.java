import java.util.Scanner;

public class ExVetor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numeros[] = new int[100];
        int contador = 0;
        int numero;
        int soma = 0;

        do {
            System.out.println("Introduza num");
            numero = input.nextInt();

            if (numero != 0) {
                numeros[contador] = numero;
                contador++;
            }
        } while(numero != 0 && contador < numeros.length);

        for (int num : numeros) {
            soma += num;
        }
        
        System.out.println("Resta da divisaoo por 2" + (soma%2));

        input.close();
    }
}
