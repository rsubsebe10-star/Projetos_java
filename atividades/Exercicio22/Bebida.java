public class Bebida {
    private String nome;
    private double preco;
    private boolean alcoolica;

    //CONSTRUTOR COM 3 PARAMETROS
    public Bebida(){
    }
    
    public Bebida(String nome, double preco, boolean alcoolica) {
        this.nome = nome;
        this.preco = preco;
        this.alcoolica = alcoolica;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }

     // MÉTODO PARA MOSTRAR OS DETALHES
    public void mostrarDetalhes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco() + " euros");
        if(isAlcoolica()){
            System.out.println("Tem álcool: Sim");
        } else{
            System.out.println("Tem álcool: Não");
        }
        System.out.println("---------------------------");
    }

    

    
}
