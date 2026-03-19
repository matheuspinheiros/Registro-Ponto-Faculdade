package br.univille.cartaoponto.app;

import br.univille.cartaoponto.service.RelatorioPontoService;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        RelatorioPontoService service = new RelatorioPontoService();

        Long funcionarioId = 1L;
        LocalDate data = LocalDate.of(2026, 3, 10);

        service.gerarRelatorio(funcionarioId, data);
    }
}
