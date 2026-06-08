package main;

public class RegraOu implements InterpretadorRegra {
    private boolean esquerda;
    private boolean direita;

    public RegraOu(RegraBooleana elementoEsquerda, RegraBooleana elementoDireita) {
        esquerda = elementoEsquerda.getValor();
        direita = elementoDireita.getValor();
    }

    public boolean interpretar() {
        return esquerda || direita;
    }
}