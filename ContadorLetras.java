public class ContadorLetras {
    String palavra;

    public ContadorLetras(String palavra){
        this.palavra = palavra;
    }

    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }
    
    public boolean validarPalavra() {
        //se comprimento for 5, tá tudo maneiro
        if (palavra.length() == 5) {
            return true;
        }
        return false;
    }
    
}
