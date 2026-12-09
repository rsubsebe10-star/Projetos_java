public class CalculoIdade {
    private int AnoAtual;
    private int AnoNascimento;
    private int Idade;
  
   public CalculoIdade(int anoAtual, int anoNascimento) {
      this.AnoAtual = anoAtual;
      this.AnoNascimento = anoNascimento;
    }

   public int idade(int AnoAtual , int AnoNascimento) {
      Idade = AnoAtual - AnoNascimento;
      return Idade;

  }   
}
