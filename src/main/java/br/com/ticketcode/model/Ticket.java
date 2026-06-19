package br.com.ticketcode.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Ticket {

    private final int numeroTicket;
    private final String titulo;
    private final String descricao;
    private final String emailSolicitante;
    private final String departamento;
    private final String versaoSistema;
    private final List<String> anexos;
    private final boolean urgente;

    private Ticket(Builder builder) {
        this.numeroTicket = builder.numeroTicket;
        this.titulo = builder.titulo;
        this.descricao = builder.descricao;
        this.emailSolicitante = builder.emailSolicitante;
        this.departamento = builder.departamento;
        this.versaoSistema = builder.versaoSistema;
        this.anexos = Collections.unmodifiableList(new ArrayList<>(builder.anexos));
        this.urgente = builder.urgente;
    }

    public int getNumeroTicket() { return numeroTicket; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getEmailSolicitante() { return emailSolicitante; }
    public String getDepartamento() { return departamento; }
    public String getVersaoSistema() { return versaoSistema; }
    public List<String> getAnexos() { return anexos; }
    public boolean isUrgente() { return urgente; }

    @Override
    public String toString() {
        return "Ticket #" + numeroTicket + "\n" +
               "Titulo: " + titulo + "\n" +
               "Descricao: " + descricao + "\n" +
               "Solicitante: " + emailSolicitante + "\n" +
               "Departamento: " + departamento + "\n" +
               "Versao do Sistema: " + versaoSistema + "\n" +
               "Anexos: " + (anexos.isEmpty() ? "Nenhum" : anexos) + "\n" +
               "Urgente: " + (urgente ? "Sim" : "Nao");
    }

    public static class Builder {

        private int numeroTicket;
        private String titulo;
        private String descricao;
        private String emailSolicitante;
        private String departamento = "Geral";
        private String versaoSistema = "Nao informada";
        private List<String> anexos = new ArrayList<>();
        private boolean urgente = false;

        public Builder numeroTicket(int numeroTicket) {
            this.numeroTicket = numeroTicket;
            return this;
        }

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }

        public Builder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder emailSolicitante(String emailSolicitante) {
            this.emailSolicitante = emailSolicitante;
            return this;
        }

        public Builder departamento(String departamento) {
            this.departamento = departamento;
            return this;
        }

        public Builder versaoSistema(String versaoSistema) {
            this.versaoSistema = versaoSistema;
            return this;
        }

        public Builder anexos(List<String> anexos) {
            this.anexos = new ArrayList<>(anexos);
            return this;
        }

        public Builder urgente(boolean urgente) {
            this.urgente = urgente;
            return this;
        }

        public Ticket build() throws Exception {
            if (numeroTicket <= 0) {
                throw new Exception("numeroTicket deve ser maior que zero.");
            }
            if (titulo == null || titulo.trim().isEmpty()) {
                throw new Exception("O campo titulo e obrigatorio.");
            }
            if (descricao == null || descricao.trim().isEmpty()) {
                throw new Exception("O campo descricao e obrigatorio.");
            }
            if (emailSolicitante == null || !emailSolicitante.contains("@")) {
                throw new Exception("O emailSolicitante e invalido. Valor recebido: " + emailSolicitante);
            }
            return new Ticket(this);
        }
    }
}
