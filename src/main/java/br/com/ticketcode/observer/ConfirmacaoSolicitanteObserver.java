package br.com.ticketcode.observer;

import java.time.format.DateTimeFormatter;

public class ConfirmacaoSolicitanteObserver implements TicketAbertoObserver {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String prazoFormatado = evento.getPrazoAtendimento().format(FORMATTER);

        System.out.println("[CONFIRMACAO] E-mail enviado para " + evento.getEmailSolicitante()
                + " - Ticket #" + evento.getNumeroTicket()
                + " recebido. Prazo: " + prazoFormatado);
    }
}
