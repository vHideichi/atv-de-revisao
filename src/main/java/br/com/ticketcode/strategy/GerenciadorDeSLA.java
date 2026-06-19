package br.com.ticketcode.strategy;

import br.com.ticketcode.model.Ticket;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorDeSLA {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void exibirPrazo(Ticket ticket, CalculadoraDeSLA estrategia) {
        LocalDateTime abertura = LocalDateTime.now();
        LocalDateTime prazo = estrategia.calcularPrazo(abertura);

        System.out.println("[SLA] Ticket #" + ticket.getNumeroTicket()
                + " | " + estrategia.getNivelDescricao()
                + " | Prazo: " + prazo.format(FORMATTER));
    }
}
