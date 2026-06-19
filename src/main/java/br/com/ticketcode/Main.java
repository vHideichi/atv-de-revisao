package br.com.ticketcode;

import br.com.ticketcode.adapter.EmailNotificadorAdapter;
import br.com.ticketcode.adapter.NotificadorDeTicket;
import br.com.ticketcode.decorator.LogTicketDecorator;
import br.com.ticketcode.decorator.ServicoDeTicket;
import br.com.ticketcode.decorator.TicketServiceImpl;
import br.com.ticketcode.decorator.ValidacaoDuplicidadeDecorator;
import br.com.ticketcode.factory.CategoriaTicketFactory;
import br.com.ticketcode.model.CategoriaTicket;
import br.com.ticketcode.model.NivelUrgencia;
import br.com.ticketcode.model.Ticket;
import br.com.ticketcode.model.TipoCategoria;
import br.com.ticketcode.observer.ConfirmacaoSolicitanteObserver;
import br.com.ticketcode.observer.FilaAtendimentoObserver;
import br.com.ticketcode.observer.MetricasObserver;
import br.com.ticketcode.observer.TicketEventPublisher;
import br.com.ticketcode.observer.TicketFacade;
import br.com.ticketcode.strategy.CalculadoraDeSLA;
import br.com.ticketcode.strategy.GerenciadorDeSLA;
import br.com.ticketcode.strategy.SLAStrategyFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Main {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) throws Exception {

        System.out.println("=== FACTORY METHOD: Criacao de Categorias ===");

        CategoriaTicket catBug = CategoriaTicketFactory.criar(TipoCategoria.BUG);
        CategoriaTicket catMelhoria = CategoriaTicketFactory.criar(TipoCategoria.MELHORIA);
        CategoriaTicket catDuvida = CategoriaTicketFactory.criar(TipoCategoria.DUVIDA);
        CategoriaTicket catAcesso = CategoriaTicketFactory.criar(TipoCategoria.ACESSO);
        CategoriaTicket catInfra = CategoriaTicketFactory.criar(TipoCategoria.INFRAESTRUTURA);

        System.out.println(catBug.getNome() + " | Peso: " + catBug.getPeso() + " | " + catBug.getDescricao());
        System.out.println(catMelhoria.getNome() + " | Peso: " + catMelhoria.getPeso() + " | " + catMelhoria.getDescricao());
        System.out.println(catDuvida.getNome() + " | Peso: " + catDuvida.getPeso() + " | " + catDuvida.getDescricao());
        System.out.println(catAcesso.getNome() + " | Peso: " + catAcesso.getPeso() + " | " + catAcesso.getDescricao());
        System.out.println(catInfra.getNome() + " | Peso: " + catInfra.getPeso() + " | " + catInfra.getDescricao());

        System.out.println("\n=== BUILDER: Montagem de Tickets ===");

        Ticket ticket1 = new Ticket.Builder()
                .numeroTicket(1)
                .titulo("Sistema travando ao salvar formulario")
                .descricao("Ao clicar em Salvar no cadastro de clientes, o sistema trava por 30 segundos.")
                .emailSolicitante("maria@devsolutions.com.br")
                .departamento("Comercial")
                .versaoSistema("2.4.1")
                .anexos(Arrays.asList("screenshot_trava.png", "log_erro.txt"))
                .urgente(true)
                .build();

        Ticket ticket2 = new Ticket.Builder()
                .numeroTicket(2)
                .titulo("Duvida sobre geracao de relatorio")
                .descricao("Como exportar o relatorio de vendas em PDF?")
                .emailSolicitante("joao@devsolutions.com.br")
                .build();

        System.out.println("Ticket 1:");
        System.out.println(ticket1);
        System.out.println("\nTicket 2:");
        System.out.println(ticket2);

        System.out.println("\nTentando criar ticket com e-mail invalido...");
        try {
            new Ticket.Builder()
                    .numeroTicket(99)
                    .titulo("Teste")
                    .descricao("Descricao.")
                    .emailSolicitante("emailsemaroba")
                    .build();
        } catch (Exception e) {
            System.out.println("Excecao capturada: " + e.getMessage());
        }

        System.out.println("\nTentando criar ticket com numero invalido...");
        try {
            new Ticket.Builder()
                    .numeroTicket(0)
                    .titulo("Teste")
                    .descricao("Descricao.")
                    .emailSolicitante("teste@dev.com")
                    .build();
        } catch (Exception e) {
            System.out.println("Excecao capturada: " + e.getMessage());
        }

        System.out.println("\n=== STRATEGY: Calculo de SLA ===");

        GerenciadorDeSLA gerenciadorSLA = new GerenciadorDeSLA();

        CalculadoraDeSLA slaCritico = SLAStrategyFactory.criar(NivelUrgencia.CRITICO);
        CalculadoraDeSLA slaAlto = SLAStrategyFactory.criar(NivelUrgencia.ALTO);
        CalculadoraDeSLA slaMedio = SLAStrategyFactory.criar(NivelUrgencia.MEDIO);
        CalculadoraDeSLA slaBaixo = SLAStrategyFactory.criar(NivelUrgencia.BAIXO);
        CalculadoraDeSLA slaPlanejado = SLAStrategyFactory.criar(NivelUrgencia.PLANEJADO);

        gerenciadorSLA.exibirPrazo(ticket1, slaCritico);
        gerenciadorSLA.exibirPrazo(ticket1, slaAlto);
        gerenciadorSLA.exibirPrazo(ticket1, slaMedio);
        gerenciadorSLA.exibirPrazo(ticket2, slaBaixo);
        gerenciadorSLA.exibirPrazo(ticket2, slaPlanejado);

        System.out.println("\n=== ADAPTER: Notificacao via E-mail ===");

        NotificadorDeTicket notificador = new EmailNotificadorAdapter();

        String prazoFormatado1 = slaCritico.calcularPrazo(LocalDateTime.now()).format(FMT);
        String prazoFormatado2 = slaBaixo.calcularPrazo(LocalDateTime.now()).format(FMT);

        notificador.notificarAbertura(ticket1, prazoFormatado1);
        System.out.println();
        notificador.notificarAbertura(ticket2, prazoFormatado2);
        System.out.println();
        notificador.notificarEncerramento(ticket1.getNumeroTicket(), "Cache reiniciado. Problema resolvido.");
        System.out.println();
        notificador.notificarEncerramento(ticket2.getNumeroTicket(), "Usuario orientado via documentacao interna.");

        System.out.println("\n=== DECORATOR: Registro com Log e Validacao ===");

        ServicoDeTicket servico = new LogTicketDecorator(
                new ValidacaoDuplicidadeDecorator(
                        new TicketServiceImpl()));

        System.out.println(servico.registrar(ticket1));
        System.out.println(servico.registrar(ticket2));

        System.out.println("\nTentando registrar ticket duplicado (#1)...");
        try {
            servico.registrar(ticket1);
        } catch (IllegalStateException e) {
            System.out.println("Excecao capturada: " + e.getMessage());
        }

        System.out.println("\n=== OBSERVER: Evento de Abertura de Ticket ===");

        ConfirmacaoSolicitanteObserver confirmacaoObserver = new ConfirmacaoSolicitanteObserver();
        FilaAtendimentoObserver filaObserver = new FilaAtendimentoObserver();
        MetricasObserver metricasObserver = new MetricasObserver();

        TicketEventPublisher publisher = new TicketEventPublisher();
        publisher.registrar(confirmacaoObserver);
        publisher.registrar(filaObserver);
        publisher.registrar(metricasObserver);

        TicketFacade facade = new TicketFacade(publisher);

        Ticket ticket3 = new Ticket.Builder()
                .numeroTicket(3)
                .titulo("Bloqueio de acesso ao sistema financeiro")
                .descricao("Usuario nao consegue logar no modulo financeiro.")
                .emailSolicitante("carlos@devsolutions.com.br")
                .departamento("Financeiro")
                .build();

        Ticket ticket4 = new Ticket.Builder()
                .numeroTicket(4)
                .titulo("Calculo incorreto de impostos na nota fiscal")
                .descricao("O calculo de ICMS apresenta resultado errado para operacoes interestaduais.")
                .emailSolicitante("ana@devsolutions.com.br")
                .departamento("Fiscal")
                .versaoSistema("3.0.0")
                .build();

        Ticket ticket5 = new Ticket.Builder()
                .numeroTicket(5)
                .titulo("Lentidao no servidor de producao")
                .descricao("O servidor principal esta respondendo com latencia acima de 2 segundos.")
                .emailSolicitante("ti@devsolutions.com.br")
                .departamento("TI")
                .build();

        Ticket ticket6 = new Ticket.Builder()
                .numeroTicket(6)
                .titulo("Relatorio de vendas exibindo dados duplicados")
                .descricao("O relatorio mensal duplica linhas ao filtrar por filial.")
                .emailSolicitante("pedro@devsolutions.com.br")
                .departamento("Comercial")
                .urgente(true)
                .build();

        System.out.println("Abrindo Ticket 3 [ACESSO / CRITICO]");
        facade.abrirTicket(ticket3, NivelUrgencia.CRITICO, catAcesso);

        System.out.println("\nAbrindo Ticket 4 [BUG / ALTO]");
        facade.abrirTicket(ticket4, NivelUrgencia.ALTO, catBug);

        System.out.println("\nAbrindo Ticket 5 [INFRAESTRUTURA / MEDIO]");
        facade.abrirTicket(ticket5, NivelUrgencia.MEDIO, catInfra);

        System.out.println("\nAbrindo Ticket 6 [BUG / BAIXO]");
        facade.abrirTicket(ticket6, NivelUrgencia.BAIXO, catBug);

        System.out.println("\nAbrindo Ticket 1 [BUG / CRITICO]");
        facade.abrirTicket(ticket1, NivelUrgencia.CRITICO, catBug);

        System.out.println("\nAbrindo Ticket 2 [DUVIDA / PLANEJADO]");
        facade.abrirTicket(ticket2, NivelUrgencia.PLANEJADO, catDuvida);

        filaObserver.exibirFila();
    }
}
