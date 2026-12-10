public class Encomendas {
    private double total;
    private int quantidadeprodutos;
    private double preco;
    private int quantidade;
    
    public Encomendas() {

    }

    
    public Encomendas(double  total, int quantidadeprodutos) {
        this.total = 0;
        this.quantidadeprodutos = 0;
    }

    public void adicionarProduto(double preco , int quantidade)  {
        if( preco > 0 && quantidade > 0) {
            total += (preco*quantidade);
            quantidadeprodutos += quantidade;
        } else {
            System.out.println("order sum first nigger");
            
        }
    }

    public void mostrarResumo() {
        System.out.println("U ate " + quantidadeprodutos + "stuff");
        System.out.println("Your total is " + total);
        System.out.printf( "Total a pagar: %.2f% % €%n" , total );
    }

    public double getTotal() {
        return total;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeprodutos() {
        return quantidadeprodutos;
    }





}



