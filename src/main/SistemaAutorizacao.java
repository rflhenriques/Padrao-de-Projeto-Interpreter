package main;

public class SistemaAutorizacao {

    public static String regra = "ativo AND admin";

    public static boolean autorizarAcesso(boolean ativo, boolean admin) {
        String expressao = regra.replace("ativo", Boolean.toString(ativo));
        expressao = expressao.replace("admin", Boolean.toString(admin));
        InterpretadorRegra interpretador = new InterpretadorRegrasAcesso(expressao);
        return interpretador.interpretar();
    }
}