public class Entrada {
    private String nome;
    private double preco;

    //Construtor com dois Parametros
    public Entrada(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
    
    //Getter devolve nome
    public String getNome() {
        return nome;
    }
    //Getter devolve preco
    public double getPreco() {
        return preco;
    }

    //Metodo para mostrar os detalhes de variaveis
    public void mostrarDetalhes (){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        
    }

}
