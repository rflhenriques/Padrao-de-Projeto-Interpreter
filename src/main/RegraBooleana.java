package main;

public class RegraBooleana implements InterpretadorRegra {
    private boolean valor;

    public RegraBooleana(boolean valor) {
        this.valor = valor;
    }

    public boolean interpretar() {
        return valor;
    }

    public boolean getValor() {
        return this.valor;
    }
}