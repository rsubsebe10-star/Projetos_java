public class PratoPeixe {
    private String nome;
    private double preco;
    private String tipoPeixe;

    //CONSTRUTOR COM TRÊS PARÂMENTROS
    public PratoPeixe(String nome, double preco, String tipoPeixe) {
        this.nome = nome;
        this.preco = preco;
        this.tipoPeixe = tipoPeixe;
    }

    public double getPreco() {
        return preco;
    }

    //MÉTODO PARA MOSTRAR DETALHES
    public void mostrarDetalhes(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Tipo de Peixe: " + tipoPeixe);
        System.out.println("-----------------------");
    }   
}
