CREATE TABLE IF NOT EXISTS departamento (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS funcionario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    matricula VARCHAR(20) NOT NULL UNIQUE,
    nome_completo VARCHAR(150) NOT NULL,
    departamento_id BIGINT NOT NULL,
    CONSTRAINT fk_funcionario_departamento
        FOREIGN KEY (departamento_id) REFERENCES departamento(id)
);

CREATE TABLE IF NOT EXISTS registro_ponto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    funcionario_id BIGINT NOT NULL,
    data_hora TIMESTAMP NOT NULL,
    CONSTRAINT fk_registro_ponto_funcionario
        FOREIGN KEY (funcionario_id) REFERENCES funcionario(id)
);

CREATE INDEX IF NOT EXISTS idx_registro_ponto_funcionario_data_hora
    ON registro_ponto (funcionario_id, data_hora);

MERGE INTO departamento (id, nome) KEY (id) VALUES
(1, 'Gestao de Pessoas'),
(2, 'Tecnologia');

MERGE INTO funcionario (id, matricula, nome_completo, departamento_id) KEY (id) VALUES
(1, '2026001', 'Matheus Pinheiro dos Santos', 1),
(2, '2026002', 'Erick Lino', 2);
MERGE INTO registro_ponto (id, funcionario_id, data_hora) KEY (id) VALUES
(1, 1, TIMESTAMP '2026-03-10 08:02:00'),
(2, 1, TIMESTAMP '2026-03-10 12:01:00'),
(3, 1, TIMESTAMP '2026-03-10 13:05:00'),
(4, 1, TIMESTAMP '2026-03-10 17:58:00'),
(5, 2, TIMESTAMP '2026-03-10 08:00:00'),
(6, 2, TIMESTAMP '2026-03-10 12:00:00'),
(7, 2, TIMESTAMP '2026-03-10 13:00:00'),
(8, 2, TIMESTAMP '2026-03-10 18:00:00');
