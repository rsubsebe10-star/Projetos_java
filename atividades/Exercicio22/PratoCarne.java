public class PratoCarne {
    private String nome;
    private double preco;
    private String acompanhamento;

    public PratoCarne(String nome, double preco, String acompanhamento) {
        this.nome = nome;
        this.preco = preco;
        this.acompanhamento = acompanhamento;
    }

    //GET do preço
    public double getPreco() {
        return preco;
    }

    //MÉTODO PARA MOSTRAR DETALHES
    public void mostrarDetalhes(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Acompanhamento: " + acompanhamento);
        System.out.println("-----------------------");
    }

    

    
}
