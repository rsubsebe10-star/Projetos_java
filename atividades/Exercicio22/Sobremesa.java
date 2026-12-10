public class Sobremesa {
    //É SEMPRE PRIVADO
    private String nome;
    private double preco;
    private boolean temAcucar;

    //CONTRUTOR COM 3 PARAMETROS
    public Sobremesa(String nome, double preco, boolean temAcucar) {
        this.nome = nome;
        this.preco = preco;
        this.temAcucar = temAcucar;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isTemAcucar() {
        return temAcucar;
    }

     // MÉTODO PARA MOSTRAR OS DETALHES
    public void mostrarDetalhes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco() + " euros");
        if(isTemAcucar()){
            System.out.println("Tem açúcar: Sim");
        } else{
            System.out.println("Tem açúcar: Não");
        }
        System.out.println("---------------------------");
    }

    

    

    
}
