package br.com.ticketcode.factory;

import br.com.ticketcode.model.CategoriaTicket;

final class CategoriasConcretas {

    private CategoriasConcretas() {}

    static final class CategoriaBug implements CategoriaTicket {
        @Override public String getNome() { return "BUG"; }
        @Override public String getDescricao() { return "Falha ou comportamento inesperado em funcionalidade existente."; }
        @Override public int getPeso() { return 5; }
    }

    static final class CategoriaMelhoria implements CategoriaTicket {
        @Override public String getNome() { return "MELHORIA"; }
        @Override public String getDescricao() { return "Solicitacao de aprimoramento ou nova funcionalidade."; }
        @Override public int getPeso() { return 3; }
    }

    static final class CategoriaDuvida implements CategoriaTicket {
        @Override public String getNome() { return "DUVIDA"; }
        @Override public String getDescricao() { return "Questionamento sobre o uso do sistema."; }
        @Override public int getPeso() { return 1; }
    }

    static final class CategoriaAcesso implements CategoriaTicket {
        @Override public String getNome() { return "ACESSO"; }
        @Override public String getDescricao() { return "Problema de autenticacao ou permissoes de acesso."; }
        @Override public int getPeso() { return 4; }
    }

    static final class CategoriaInfraestrutura implements CategoriaTicket {
        @Override public String getNome() { return "INFRAESTRUTURA"; }
        @Override public String getDescricao() { return "Problemas relacionados a servidores, rede ou banco de dados."; }
        @Override public int getPeso() { return 5; }
    }
}
