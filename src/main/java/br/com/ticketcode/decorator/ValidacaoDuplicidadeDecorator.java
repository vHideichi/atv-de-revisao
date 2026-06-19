package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.util.HashSet;
import java.util.Set;

public class ValidacaoDuplicidadeDecorator implements ServicoDeTicket {

    private final ServicoDeTicket servicoDecorado;
    private final Set<Integer> numerosRegistrados = new HashSet<>();

    public ValidacaoDuplicidadeDecorator(ServicoDeTicket servicoDecorado) {
        this.servicoDecorado = servicoDecorado;
    }

    @Override
    public String registrar(Ticket ticket) {
        int numero = ticket.getNumeroTicket();

        if (numerosRegistrados.contains(numero)) {
            throw new IllegalStateException("Ticket #" + numero + " ja existe no sistema.");
        }

        numerosRegistrados.add(numero);
        return servicoDecorado.registrar(ticket);
    }
}
