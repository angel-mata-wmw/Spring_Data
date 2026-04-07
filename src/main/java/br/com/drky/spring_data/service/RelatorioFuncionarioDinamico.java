package br.com.drky.spring_data.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import br.com.drky.spring_data.orm.Funcionario;
import br.com.drky.spring_data.repository.FuncionarioRepository;
import br.com.drky.spring_data.specification.SpecificationFuncionario;

@Service
public class RelatorioFuncionarioDinamico {
	
	private final FuncionarioRepository repository;
	private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public RelatorioFuncionarioDinamico(FuncionarioRepository repository) {
		this.repository = repository;
	}
	
	public void inicio(Scanner scanner) {
		
		System.out.print("Escreva o nome: ");
		String nome = scanner.nextLine();
		
		if(nome.equalsIgnoreCase("NULL")) {
			nome = null;
		}
		
		System.out.print("Digite o CPF: ");
		String cpf = scanner.nextLine();
		
		if(cpf.equalsIgnoreCase("NULL")) {
			cpf = null;
		}
		
		System.out.print("Digite o Salario: ");
		Double sal = scanner.nextDouble();
		BigDecimal salario = new BigDecimal(10);
		if(sal <= 0) {
			sal = null;
		}else {
			salario = BigDecimal.valueOf(sal);
		}
		
		System.out.print("Escreva a data de contratação: ");
		String dataString = scanner.next();
		LocalDate data;
		
		if(dataString.equalsIgnoreCase("NULL")) {
			data = null;
		}else {
			data = LocalDate.parse(dataString, dtf);
		}
		
		List<Funcionario> funcionarios = repository.findAll(Specification
				.where(SpecificationFuncionario.nome(nome)
					   .or(SpecificationFuncionario.cpf(cpf))
					   .or(SpecificationFuncionario.salario(salario))
					   .or(SpecificationFuncionario.dataContratacao(data))));
		
		funcionarios.forEach(System.out::println);
	}
}