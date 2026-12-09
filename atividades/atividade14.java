
public class atividade14 {
    public static void main(String[] args) {
        
        int [] dias = {31,28,30,31,30,30,31,31,30,31,30};

        

        String [] meses = {"jan","feb","mar","abr","maio","jun","july","aogosto","set","out","nov","dez"};
        
        
        // for (int ano = 0; ano<meses.length;ano++){
        // System.out.println("The month " + meses[ano] + " has " + dias[ano] + " days");
        //}

        int i = 0;
        for (int dia : dias) {
            System.out.println("The month " + meses[i] + " has " + dia + " days");
            i++;
        }
        


        }

        

    }


