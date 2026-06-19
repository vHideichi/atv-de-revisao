package br.com.ticketcode.observer;

import java.util.HashMap;
import java.util.Map;

public class MetricasObserver implements TicketAbertoObserver {

    private final Map<String, Integer> contagemPorCategoria = new HashMap<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String categoria = evento.getNomeCategoria();
        int total = contagemPorCategoria.merge(categoria, 1, Integer::sum);

        System.out.println("[METRICAS] Categoria '" + categoria
                + "': " + total + " ticket(s) aberto(s) no total.");
    }

    public Map<String, Integer> getContagemPorCategoria() {
        return new HashMap<>(contagemPorCategoria);
    }
}
