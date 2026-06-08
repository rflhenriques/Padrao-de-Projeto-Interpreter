package main;

public class Usuario {
    private boolean ativo;
    private boolean admin;

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public boolean solicitarAcesso() {
        return SistemaAutorizacao.autorizarAcesso(this.ativo, this.admin);
    }
}