package br.univille.cartaoponto.service;
import br.univille.cartaoponto.dao.FuncionarioDAO;
import br.univille.cartaoponto.dao.RegistroPontoDAO;
import br.univille.cartaoponto.model.Funcionario;
import br.univille.cartaoponto.model.RegistroPonto;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RelatorioPontoService {
    private static final DateTimeFormatter DATA_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter HORA_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final FuncionarioDAO funcionarioDAO;
    private final RegistroPontoDAO registroPontoDAO;

    public RelatorioPontoService() {
        this.funcionarioDAO = new FuncionarioDAO();
        this.registroPontoDAO = new RegistroPontoDAO();
    }

    public void gerarRelatorio(Long funcionarioId, LocalDate data) {
        Funcionario funcionario = funcionarioDAO.buscarPorId(funcionarioId);

        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }

        List<RegistroPonto> registros = registroPontoDAO.buscarPorFuncionarioEData(funcionarioId, data);

        System.out.println("RELATORIO DE PONTO");
        System.out.println("Funcionario : " + funcionario.getNomeCompleto());
        System.out.println("Departamento : " + funcionario.getDepartamento().getNome());
        System.out.println("Data : " + data.format(DATA_FORMATTER));
        System.out.println();
        System.out.printf("%-8s %-8s %-8s%n", "Entrada", "Saida", "Horas");
        System.out.println("----------------------------");

        Duration total = Duration.ZERO;

        for (int i = 0; i + 1 < registros.size(); i += 2) {
            LocalDateTime entrada = registros.get(i).getDataHora();
            LocalDateTime saida = registros.get(i + 1).getDataHora();
            Duration periodo = Duration.between(entrada, saida);

            if (periodo.isNegative()) {
                continue;
            }

            total = total.plus(periodo);

            System.out.printf(
                    "%-8s %-8s %-8s%n",
                    entrada.toLocalTime().format(HORA_FORMATTER),
                    saida.toLocalTime().format(HORA_FORMATTER),
                    formatarDuracao(periodo)
            );
        }

        System.out.println();
        System.out.println("----------------------------");
        System.out.println("Total trabalhado : " + formatarDuracao(total));

        if (registros.size() % 2 != 0) {
            System.out.println("Observacao: existe um registro sem par que foi desconsiderado no calculo.");
        }
    }

    private String formatarDuracao(Duration duracao) {
        long horas = duracao.toHours();
        long minutos = duracao.minusHours(horas).toMinutes();
        return String.format("%02d:%02d", horas, minutos);
    }
}
