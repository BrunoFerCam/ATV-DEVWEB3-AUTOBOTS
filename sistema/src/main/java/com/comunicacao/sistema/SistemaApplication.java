package com.comunicacao.sistema;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.comunicacao.sistema.entidades.Cliente;
import com.comunicacao.sistema.entidades.Funcionario;
import com.comunicacao.sistema.entidades.ProdutoServico;
import com.comunicacao.sistema.entidades.Veiculo;
import com.comunicacao.sistema.entidades.Venda;
import com.comunicacao.sistema.repositorios.RepositorioCliente;
import com.comunicacao.sistema.repositorios.RepositorioFuncionario;
import com.comunicacao.sistema.repositorios.RepositorioProdutoServico;
import com.comunicacao.sistema.repositorios.RepositorioVeiculo;
import com.comunicacao.sistema.repositorios.RepositorioVenda;

@SpringBootApplication
public class SistemaApplication implements CommandLineRunner {

	@Autowired
	private RepositorioCliente repositorioCliente;

	@Autowired
	private RepositorioFuncionario repositorioFuncionario;

	@Autowired
	private RepositorioProdutoServico repositorioProdutoServico;

	@Autowired
	private RepositorioVeiculo repositorioVeiculo;

	@Autowired
	private RepositorioVenda repositorioVenda;

	public static void main(String[] args) {
		SpringApplication.run(SistemaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (repositorioCliente.count() == 0) {
			repositorioCliente.save(new Cliente(null, "João Silva", "joao@empresa.com", 1L));
			repositorioFuncionario.save(new Funcionario(null, "Maria Souza", "Atendente", 1L));
			repositorioProdutoServico.save(new ProdutoServico(null, "Manutenção", 150.0, 1L));
			repositorioVeiculo.save(new Veiculo(null, "ABC-1234", "Gol", 1L));
			repositorioVenda.save(
    		new Venda(
        	null,
       		1L,
        	150.0,
        	1L,
        	LocalDate.now()
    			)
			);
		}
	}
}