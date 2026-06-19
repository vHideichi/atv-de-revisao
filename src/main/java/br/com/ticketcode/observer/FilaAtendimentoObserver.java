package br.com.ticketcode.observer;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FilaAtendimentoObserver implements TicketAbertoObserver {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final List<String> fila = new ArrayList<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String entrada = "#" + evento.getNumeroTicket()
                + " | " + evento.getTituloTicket()
                + " | " + evento.getNivelUrgencia()
                + " | Prazo: " + evento.getPrazoAtendimento().format(FORMATTER);

        fila.add(entrada);

        System.out.println("[FILA] Ticket #" + evento.getNumeroTicket()
                + " adicionado. Total na fila: " + fila.size() + " ticket(s).");
    }

    public void exibirFila() {
        System.out.println("\nFILA DE ATENDIMENTO - " + fila.size() + " ticket(s):");
        for (int i = 0; i < fila.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + fila.get(i));
        }
    }
}
