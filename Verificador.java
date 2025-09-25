public class Verificador {
    //variaveis das cores
    final String VERDE = "\u001b[42m";
    final String AMARELO = "\u001b[43m";
    final String RESET = "\u001b[0m";

    //variáveis que armazenam as strings
    String alvo;
    String chute;

    // construtor
    public Verificador(String alvo) {
        this.alvo=alvo;
    }

    // cada chute, novo valor
    public void setChute(String chute) {
        this.chute=chute;
    }

    // verificar cada letra
    public void verificar() {
        //instancia array que vai registrar posições do alvo já analisadas
        boolean[] alvoUsado = new boolean[alvo.length()];
        //instancia array que vai armazenar a ordem das cores de fundo dos caracteres
        String[] cores = new String[alvo.length()];

        //primeiro for-loop registra todos os caracteres corretos e posição correta
        for (int i = 0; i<alvo.length(); i++)
        {   
            //mesmo caractere no mesmo lugar, cor verde
            if (chute.charAt(i) == alvo.charAt(i))
            {
                cores[i] = VERDE;
                alvoUsado[i] = true;
            }
        }

        //segunda passada marca letras corretas, mas posição errada
        for(int i = 0; i<alvo.length(); i++)
        {
            //se a posição já for verde, pula
            if (cores[i] == VERDE) continue;

            //armazena letra atual do chute
            char letra = chute.charAt(i);
            //registra se encontrou ou não a letra atual em uma posição amarela
            boolean achou = false;

            //outro for-loop procura posição no alvo que não está marcada como VERDE
            for (int j = 0; j<alvo.length(); j++)
            {
                if (!alvoUsado[j] && alvo.charAt(j) == letra)
                {
                    //posição não registrada
                    cores[i] = AMARELO; // armazena na posição da letra do chute
                    alvoUsado[j] = true; //armazena na posição da letra do alvo
                    achou = true;
                    break;
                }       
            }

            //não encontrou a letra na palavra alvo, registre a cor preta no array cores
            if(!achou)
            {
                cores[i] = RESET;
            }
        }
        
        //imprime cada letra do chute com as cores certas
        for (int i = 0; i<chute.length(); i++)
        {
            System.out.print(cores[i]+chute.charAt(i)+RESET);
        }

        //pula linha depois de imprimir cada letra
        System.out.println();
    }

}
