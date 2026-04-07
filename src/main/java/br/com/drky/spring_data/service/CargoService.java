package br.com.drky.spring_data.service;

import java.util.Scanner;

import org.springframework.stereotype.Service;

import br.com.drky.spring_data.orm.Cargo;
import br.com.drky.spring_data.repository.CargoRepository;

@Service
public class CargoService {

	private final CargoRepository repository;
	
	private Boolean system = true;

	public CargoService(CargoRepository repository) {
		this.repository = repository;
	}
	
	public void inicio(Scanner scanner) {
		
		while(system) {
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
					cadastrarCargo(scanner);
					break;
				}
				case 2 -> {
					atualizarCargo(scanner);
					break;
				}
				case 3 -> {
					listarCargos();
					break;
				}
				case 4 -> {
					excluirCargo(scanner);
					break;
				}
				default -> {
					this.system = false;
					break;
				}
			}
		}
	}
	
	public void cadastrarCargo(Scanner scanner) {
		
		System.out.print("Descrição do novo cargo: ");
		String descricao = scanner.nextLine();
		Cargo cargo = new Cargo(descricao);
		repository.save(cargo);
		System.out.println("Cargo Cadastrado com Sucesso!!");
	}
	
	public void atualizarCargo(Scanner scanner) {
		
		System.out.print("Digite o ID do Cargo: ");
		Integer id = scanner.nextInt();
		
		scanner.nextLine();
		
		System.out.print("Descrição do Cargo: ");
		String desc = scanner.nextLine();
		
		Cargo cargo = new Cargo();
		cargo.setId(id);
		cargo.setDescricao(desc);
		
		repository.save(cargo);
		System.out.println("Cargo Atualizado com Sucesso!!");
	}
	
	public void listarCargos() {
		Iterable<Cargo> cargos = repository.findAll();
		cargos.forEach(c -> System.out.println(c));
	}
	
	public void excluirCargo(Scanner scanner) {
		System.out.print("Digite o ID do Cargo: ");
		Integer id = scanner.nextInt();
		scanner.nextLine();
		
		repository.deleteById(id);
		System.out.println("Cargo excluido com sucesso!!");
	}
}