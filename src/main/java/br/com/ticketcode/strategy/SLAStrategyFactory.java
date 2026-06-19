package br.com.ticketcode.strategy;

import br.com.ticketcode.model.NivelUrgencia;

public final class SLAStrategyFactory {

    private SLAStrategyFactory() {}

    public static CalculadoraDeSLA criar(NivelUrgencia nivel) throws Exception {
        if (nivel == null) {
            throw new Exception("O NivelUrgencia nao pode ser nulo.");
        }
        switch (nivel) {
            case CRITICO:   return new SLAStrategiesConcretas.SLACritico();
            case ALTO:      return new SLAStrategiesConcretas.SLAAlto();
            case MEDIO:     return new SLAStrategiesConcretas.SLAMedio();
            case BAIXO:     return new SLAStrategiesConcretas.SLABaixo();
            case PLANEJADO: return new SLAStrategiesConcretas.SLAPlanejado();
            default:
                throw new Exception("NivelUrgencia nao reconhecido: " + nivel);
        }
    }
}
