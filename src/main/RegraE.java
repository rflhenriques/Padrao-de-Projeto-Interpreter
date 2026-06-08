package main;

public class RegraE implements InterpretadorRegra {
    private boolean esquerda;
    private boolean direita;

    public RegraE(RegraBooleana elementoEsquerda, RegraBooleana elementoDireita) {
        esquerda = elementoEsquerda.getValor();
        direita = elementoDireita.getValor();
    }

    public boolean interpretar() {
        return esquerda && direita;
    }
}