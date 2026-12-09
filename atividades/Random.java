public class Random {
    public static void main(String[] args) {
        System.out.println(idade(2024,1945));
    }

    public static int idade(int AnoAtual , int anoNascimento) {
        int idade = AnoAtual - anoNascimento;

        return idade;
    }
}
