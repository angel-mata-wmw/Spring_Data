package br.com.drky.spring_data.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import br.com.drky.spring_data.orm.Funcionario;
import br.com.drky.spring_data.orm.FuncionarioProjecao;
import br.com.drky.spring_data.repository.FuncionarioRepository;

@Service
public class RelatorioService {

	private Boolean system = true;
	private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private final FuncionarioRepository funcionarioRepository;

	public RelatorioService(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}

	public void inicio(Scanner scanner) {

		while (system) {
			System.out.println("\n0 - Sair");
			System.out.println("1 - Buscar funcionarios por nome");
			System.out.println("2 - Buscar funcionarios por nome, salario e data de contratação");
			System.out.println("3 - Buscar funcionarios por data de contratação");
			System.out.println("4 - Buscar funcionarios Id, Nome e Salário");
			System.out.print("Selecione uma das opçoes: ");
			int opt = scanner.nextInt();
			scanner.nextLine();

			switch (opt) {
			case 1 -> {
				listarFuncionariosPorNome(scanner);
				break;
			}
			case 2 -> {
				listarFuncionariosPorNomeSalarioDataContratacao(scanner);
				break;
			}
			case 3 -> {
				listarFuncionariosPorDataContratacao(scanner);
				break;
			}
			case 4 -> {
				listarFuncionariosIdNomeSalario();
				break;
			}
			default -> {
				this.system = false;
				break;
			}
			}
		}
	}

	public void listarFuncionariosPorNome(Scanner scanner) {
		
		System.out.print("Escreva o nome: ");
		String nome = scanner.nextLine();
		
		List<Funcionario> funcionarios = funcionarioRepository.findByNome(nome);
		funcionarios.forEach(f -> System.out.println(f));
	}

	public void listarFuncionariosPorNomeSalarioDataContratacao(Scanner scanner) {
		
		System.out.print("Escreva o nome: ");
		String nome = scanner.nextLine();
		
		System.out.print("Salario: ");
		BigDecimal salario = BigDecimal.valueOf(scanner.nextDouble());
		
		System.out.print("Data de Contratação: ");
		String data = scanner.next();
		LocalDate localDate = LocalDate.parse(data,dtf);
		
		List<Funcionario> funcionarios = funcionarioRepository.findNomeSalarioDataContratacao(nome, salario, localDate);
		funcionarios.forEach(f -> System.out.println(f));
	}
	
	public void listarFuncionariosPorDataContratacao(Scanner scanner) {
		
		System.out.print("Data de Contratação: ");
		String data = scanner.next();
		LocalDate localDate = LocalDate.parse(data,dtf);
		
		List<Funcionario> funcionarios = funcionarioRepository.findByDataContratacao(localDate);
		funcionarios.forEach(f -> System.out.println(f));
	}
	
	public void listarFuncionariosIdNomeSalario() {
		List<FuncionarioProjecao> func = funcionarioRepository.GetFuncionarioIdNomeSalario();
		func.forEach(f -> System.out.println("Funcionario: ID: "+ f.getId() +" | Nome: "+ f.getNome() +" | Salário: "+ f.getSalario()));
	}
}