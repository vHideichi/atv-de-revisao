package br.com.ticketcode.adapter;

import br.com.ticketcode.model.Ticket;

public class EmailNotificadorAdapter implements NotificadorDeTicket {

    private final SistemaEmailFornecedor sistemaEmailFornecedor;

    public EmailNotificadorAdapter() {
        this.sistemaEmailFornecedor = new SistemaEmailFornecedor();
    }

    @Override
    public void notificarAbertura(Ticket ticket, String prazoFormatado) {
        String destinatario = ticket.getEmailSolicitante();
        String assunto = "Ticket #" + ticket.getNumeroTicket() + " aberto";
        String corpo = "Seu ticket foi registrado com sucesso.\n"
                + "Titulo: " + ticket.getTitulo() + "\n"
                + "Prazo: " + prazoFormatado;

        sistemaEmailFornecedor.enviarMensagem(destinatario, assunto, corpo);
    }

    @Override
    public void notificarEncerramento(int numeroTicket, String resolucao) {
        String destinatario = "suporte@devsolutions.com.br";
        String detalhe = "Ticket #" + numeroTicket + " encerrado. Resolucao: " + resolucao;

        sistemaEmailFornecedor.enviarAlerta(destinatario, "TICKET_FECHADO", detalhe);
    }
}
