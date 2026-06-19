package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

final class SLAStrategiesConcretas {

    private SLAStrategiesConcretas() {}

    static final class SLACritico implements CalculadoraDeSLA {
        @Override
        public LocalDateTime calcularPrazo(LocalDateTime abertura) {
            return abertura.plusHours(4);
        }
        @Override
        public String getNivelDescricao() {
            return "CRITICO - Atendimento em ate 4 horas";
        }
    }

    static final class SLAAlto implements CalculadoraDeSLA {
        @Override
        public LocalDateTime calcularPrazo(LocalDateTime abertura) {
            return abertura.plusHours(8);
        }
        @Override
        public String getNivelDescricao() {
            return "ALTO - Atendimento em ate 8 horas";
        }
    }

    static final class SLAMedio implements CalculadoraDeSLA {
        @Override
        public LocalDateTime calcularPrazo(LocalDateTime abertura) {
            return abertura.plusHours(24);
        }
        @Override
        public String getNivelDescricao() {
            return "MEDIO - Atendimento em ate 24 horas";
        }
    }

    static final class SLABaixo implements CalculadoraDeSLA {
        @Override
        public LocalDateTime calcularPrazo(LocalDateTime abertura) {
            return abertura.plusHours(72);
        }
        @Override
        public String getNivelDescricao() {
            return "BAIXO - Atendimento em ate 72 horas";
        }
    }

    static final class SLAPlanejado implements CalculadoraDeSLA {
        @Override
        public LocalDateTime calcularPrazo(LocalDateTime abertura) {
            return abertura.plusHours(168);
        }
        @Override
        public String getNivelDescricao() {
            return "PLANEJADO - Atendimento em ate 168 horas (7 dias)";
        }
    }
}
