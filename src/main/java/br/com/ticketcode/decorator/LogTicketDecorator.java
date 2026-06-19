package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogTicketDecorator implements ServicoDeTicket {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final ServicoDeTicket servicoDecorado;

    public LogTicketDecorator(ServicoDeTicket servicoDecorado) {
        this.servicoDecorado = servicoDecorado;
    }

    @Override
    public String registrar(Ticket ticket) {
        String agora = LocalDateTime.now().format(FORMATTER);

        System.out.println("[LOG] " + agora
                + " - Registrando ticket #" + ticket.getNumeroTicket()
                + " - Solicitante: " + ticket.getEmailSolicitante());

        String resultado = servicoDecorado.registrar(ticket);

        String depois = LocalDateTime.now().format(FORMATTER);
        System.out.println("[LOG] " + depois
                + " - Ticket #" + ticket.getNumeroTicket() + " processado.");

        return resultado;
    }
}
