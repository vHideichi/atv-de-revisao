package br.com.ticketcode.factory;

import br.com.ticketcode.model.CategoriaTicket;
import br.com.ticketcode.model.TipoCategoria;

public final class CategoriaTicketFactory {

    private CategoriaTicketFactory() {}

    public static CategoriaTicket criar(TipoCategoria tipo) throws Exception {
        if (tipo == null) {
            throw new Exception("O TipoCategoria nao pode ser nulo.");
        }
        switch (tipo) {
            case BUG:            return new CategoriasConcretas.CategoriaBug();
            case MELHORIA:       return new CategoriasConcretas.CategoriaMelhoria();
            case DUVIDA:         return new CategoriasConcretas.CategoriaDuvida();
            case ACESSO:         return new CategoriasConcretas.CategoriaAcesso();
            case INFRAESTRUTURA: return new CategoriasConcretas.CategoriaInfraestrutura();
            default:
                throw new Exception("TipoCategoria nao reconhecido: " + tipo);
        }
    }
}
