package br.com.drky.spring_data.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import br.com.drky.spring_data.orm.Cargo;
import br.com.drky.spring_data.orm.Funcionario;
import br.com.drky.spring_data.orm.UnidadeTrabalho;
import br.com.drky.spring_data.repository.CargoRepository;
import br.com.drky.spring_data.repository.FuncionarioRepository;
import br.com.drky.spring_data.repository.UnidadeTrabalhoRepository;
@Service
public class FuncionarioService {

	private Boolean system = true;

	private final CargoRepository cargoRepository;
	private final FuncionarioRepository funcionarioRepository;
	private final UnidadeTrabalhoRepository unidadeTrabalhoRepository;

	public FuncionarioService(FuncionarioRepository funcionarioRepository, CargoRepository cargoRepository,
			UnidadeTrabalhoRepository unidadeTrabalhoRepository) {
		this.cargoRepository = cargoRepository;
		this.funcionarioRepository = funcionarioRepository;
		this.unidadeTrabalhoRepository = unidadeTrabalhoRepository;
	}

	public void inicio(Scanner scanner) {

		while (system) {
			System.out.println("\n0 - Sair");
			System.out.println("1 - Cadastrar");
			System.out.println("2 - Atualizar");
			System.out.println("3 - Listar");
			System.out.println("4 - Excluir");
			System.out.print("Selecione uma das opçoes: ");
			int opt = scanner.nextInt();
			scanner.nextLine();

			switch (opt) {
			case 1 -> {
				cadastrarFuncionario(scanner);
				break;
			}
			case 2 -> {
				atualizarFuncionario(scanner);
				break;
			}
			case 3 -> {
				listarFuncionarios(scanner);
				break;
			}
			case 4 -> {
				excluirFuncionario(scanner);
				break;
			}
			default -> {
				this.system = false;
				break;
			}
			}
		}
	}
	
	private List<UnidadeTrabalho> unidade(Scanner scanner) {
        Boolean isTrue = true;
        List<UnidadeTrabalho> unidades = new ArrayList<>();

        while (isTrue) {
            System.out.print("Digite o ID da Unidade de Trabalho (Para sair digite 0): ");
            Integer unidadeId = scanner.nextInt();

            if(unidadeId != 0) {
                Optional<UnidadeTrabalho> unidade = unidadeTrabalhoRepository.findById(unidadeId);
                unidades.add(unidade.get());
            } else {
                isTrue = false;
            }
            System.out.println("");
        }

        return unidades;
    }

	public void cadastrarFuncionario(Scanner scanner) {

		System.out.print("Escreva o nome: ");
		String nome = scanner.nextLine();

		System.out.print("Escreva o CPF: ");
		String cpf = scanner.nextLine();

		System.out.print("Escreva o Salário: ");
		BigDecimal salario = BigDecimal.valueOf(scanner.nextDouble());
		scanner.nextLine();
		
		System.out.print("Digite o ID do Cargo: ");
        Integer cargoId = scanner.nextInt();
        scanner.nextLine();

		Funcionario func = new Funcionario(nome, cpf, salario);
		
		List<UnidadeTrabalho> unidades = unidade(scanner);
        Optional<Cargo> cargo = cargoRepository.findById(cargoId);
        
        func.setCargo(cargo.get());
        func.setUnidades(unidades);

		funcionarioRepository.save(func);
		System.out.println("Funcionario Cadastrado com Sucesso!!");
	}

	public void atualizarFuncionario(Scanner scanner) {

		System.out.print("Escreva o nome: ");
		String nome = scanner.nextLine();

		System.out.print("Escreva o CPF: ");
		String cpf = scanner.nextLine();

		System.out.print("Escreva o Salário: ");
		BigDecimal salario = BigDecimal.valueOf(scanner.nextDouble());
		scanner.nextLine();
		
		System.out.print("Digite o ID do Cargo: ");
        Integer cargoId = scanner.nextInt();
        scanner.nextLine();
        
		Funcionario func = new Funcionario(nome, cpf, salario);
		
        Optional<Cargo> cargo = cargoRepository.findById(cargoId);
        func.setCargo(cargo.get());

		funcionarioRepository.save(func);
		System.out.println("Funcionario Atualizado com Sucesso!!");
	}

	public void listarFuncionarios(Scanner scanner) {
		
		System.out.print("Escolha a pagina: ");
		Integer page = scanner.nextInt();
		scanner.nextLine();
		
		Pageable pageable = PageRequest.of(page, 5, Sort.by(Sort.Direction.ASC, "nome"));
		
		 Page<Funcionario> func = funcionarioRepository.findAll(pageable);
		 
		 System.out.println(func);
		 System.out.println("Pagina atual "+func.getNumber());
		 System.out.println("Total de elementos: "+func.getTotalElements());
		 func.forEach(f -> System.out.println(f));
	}

	public void excluirFuncionario(Scanner scanner) {
		System.out.print("Digite o ID do Funcionario: ");
		Integer id = scanner.nextInt();
		scanner.nextLine();

		funcionarioRepository.deleteById(id);
		System.out.println("Cargo excluido com sucesso!!");
	}
}