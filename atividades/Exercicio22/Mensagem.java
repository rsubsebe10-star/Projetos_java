public class Mensagem {

    //Variaveis
    private String nome;

    //Passagem de dados
    public Mensagem (String nome){

        this.nome = nome;

    }




    public void mensagemBoasVindas() {

        System.out.println(" Seja Bem-vindo, " + nome + "!");
        System.out.println("---------------------------");
        
    }

    public void mensagemdespedida() {

        //Mensagem de despedida
        System.out.println("---------------------------");
        System.out.println(" Até logo, " + nome + "!");

    }

    public void mostrarerro() {

        //Mensagem de erro
        System.out.println("Erro: Opção inválida. Por favor, tente novamente.");
        
    }
}

