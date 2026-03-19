package br.univille.cartaoponto.model;

import java.time.LocalDateTime;

public class RegistroPonto {
    private Long id;
    private Long funcionarioId;
    private LocalDateTime dataHora;

    public RegistroPonto() {
    }

    public RegistroPonto(Long id, Long funcionarioId, LocalDateTime dataHora) {
        this.id = id;
        this.funcionarioId = funcionarioId;
        this.dataHora = dataHora;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(Long funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
