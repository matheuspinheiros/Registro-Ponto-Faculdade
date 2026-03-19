package br.univille.cartaoponto.dao;

import br.univille.cartaoponto.factory.ConnectionFactory;
import br.univille.cartaoponto.model.RegistroPonto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroPontoDAO {

    public List<RegistroPonto> buscarPorFuncionarioEData(Long funcionarioId, LocalDate data) {
        String sql = """
                SELECT id, funcionario_id, data_hora
                FROM registro_ponto
                WHERE funcionario_id = ?
                  AND data_hora >= ?
                  AND data_hora < ?
                ORDER BY data_hora
                """;

        LocalDateTime inicio = data.atStartOfDay();
        LocalDateTime fim = data.plusDays(1).atStartOfDay();
        List<RegistroPonto> registros = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, funcionarioId);
            stmt.setTimestamp(2, Timestamp.valueOf(inicio));
            stmt.setTimestamp(3, Timestamp.valueOf(fim));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    RegistroPonto registro = new RegistroPonto(
                            rs.getLong("id"),
                            rs.getLong("funcionario_id"),
                            rs.getTimestamp("data_hora").toLocalDateTime()
                    );
                    registros.add(registro);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar registros de ponto.", e);
        }

        return registros;
    }
}
