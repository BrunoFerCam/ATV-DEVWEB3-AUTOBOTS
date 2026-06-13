INSERT INTO cliente (nome, email, id_empresa)
VALUES ('João Silva', 'joao@empresa.com', 1);

INSERT INTO cliente (nome, email, id_empresa)
VALUES ('Ana Costa', 'ana@empresa.com', 1);

INSERT INTO cliente (nome, email, id_empresa)
VALUES ('Carlos Lima', 'carlos@empresa.com', 2);

-- Insert into Aluno: Bruno F. C.

INSERT INTO funcionario (nome, cargo, id_empresa)
VALUES ('Maria Souza', 'Atendente', 1);

INSERT INTO funcionario (nome, cargo, id_empresa)
VALUES ('Pedro Santos', 'Mecânico', 1);

INSERT INTO funcionario (nome, cargo, id_empresa)
VALUES ('Juliana Alves', 'Gerente', 2);


INSERT INTO produto_servico (nome, valor, id_empresa)
VALUES ('Troca de Óleo', 150.0, 1);

INSERT INTO produto_servico (nome, valor, id_empresa)
VALUES ('Alinhamento', 120.0, 1);

INSERT INTO produto_servico (nome, valor, id_empresa)
VALUES ('Pastilha de Freio', 280.0, 2);


INSERT INTO veiculo (placa, modelo, id_empresa)
VALUES ('ABC-1234', 'Gol', 1);

INSERT INTO veiculo (placa, modelo, id_empresa)
VALUES ('DEF-5678', 'Corolla', 1);

INSERT INTO veiculo (placa, modelo, id_empresa)
VALUES ('GHI-9012', 'Virtus', 2);


INSERT INTO venda (id_cliente, valor, id_empresa, data_venda)
VALUES (1, 150.0, 1, '2026-01-15');

INSERT INTO venda (id_cliente, valor, id_empresa, data_venda)
VALUES (2, 320.0, 1, '2026-03-10');

INSERT INTO venda (id_cliente, valor, id_empresa, data_venda)
VALUES (3, 450.0, 2, '2026-06-20');