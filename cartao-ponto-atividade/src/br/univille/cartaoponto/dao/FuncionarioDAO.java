package br.univille.cartaoponto.dao;

import br.univille.cartaoponto.factory.ConnectionFactory;
import br.univille.cartaoponto.model.Departamento;
import br.univille.cartaoponto.model.Funcionario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FuncionarioDAO {

    public Funcionario buscarPorId(Long id) {
        String sql = """
                SELECT f.id AS funcionario_id,
                       f.matricula,
                       f.nome_completo,
                       d.id AS departamento_id,
                       d.nome AS departamento_nome
                FROM funcionario f
                INNER JOIN departamento d ON d.id = f.departamento_id
                WHERE f.id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Departamento departamento = new Departamento(
                            rs.getLong("departamento_id"),
                            rs.getString("departamento_nome")
                    );

                    return new Funcionario(
                            rs.getLong("funcionario_id"),
                            rs.getString("matricula"),
                            rs.getString("nome_completo"),
                            departamento
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar funcionario por id.", e);
        }

        return null;
    }
}
