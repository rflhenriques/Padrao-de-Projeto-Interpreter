package main;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class InterpretadorRegrasAcesso implements InterpretadorRegra {

    private InterpretadorRegra interpretadorInicial;

    public InterpretadorRegrasAcesso(String contexto) {
        Stack<InterpretadorRegra> pilhaInterpretadores = new Stack<>();
        List<String> elementos = Arrays.asList(contexto.split(" "));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (elemento.equalsIgnoreCase("true") || elemento.equalsIgnoreCase("false")) {
                pilhaInterpretadores.push(new RegraBooleana(Boolean.parseBoolean(elemento)));
            } else if (elemento.equals("AND")) {
                if (!iterator.hasNext())
                    throw new IllegalArgumentException("Regra inválida");
                RegraBooleana elementoEsquerda = (RegraBooleana) pilhaInterpretadores.pop();
                RegraBooleana elementoDireita = new RegraBooleana(Boolean.parseBoolean(iterator.next()));
                RegraE interpretador = new RegraE(elementoEsquerda, elementoDireita);
                pilhaInterpretadores.push(new RegraBooleana(interpretador.interpretar()));
            } else if (elemento.equals("OR")) {
                if (!iterator.hasNext())
                    throw new IllegalArgumentException("Regra inválida");
                RegraBooleana elementoEsquerda = (RegraBooleana) pilhaInterpretadores.pop();
                RegraBooleana elementoDireita = new RegraBooleana(Boolean.parseBoolean(iterator.next()));
                RegraOu interpretador = new RegraOu(elementoEsquerda, elementoDireita);
                pilhaInterpretadores.push(new RegraBooleana(interpretador.interpretar()));
            } else {
                throw new IllegalArgumentException("Regra com elemento inválido");
            }
        }
        interpretadorInicial = pilhaInterpretadores.pop();
    }

    public boolean interpretar() {
        return interpretadorInicial.interpretar();
    }
}