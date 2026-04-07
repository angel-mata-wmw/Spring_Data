package br.com.drky.spring_data.service;

import java.util.Scanner;

import org.springframework.stereotype.Service;

import br.com.drky.spring_data.orm.UnidadeTrabalho;
import br.com.drky.spring_data.repository.UnidadeTrabalhoRepository;

@Service
public class UnidadeTrabalhoService {

	private final UnidadeTrabalhoRepository repository;
	
	private Boolean system = true;

	public UnidadeTrabalhoService(UnidadeTrabalhoRepository repository) {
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
					cadastrarUnidadeDeTrabalho(scanner);
					break;
				}
				case 2 -> {
					atualizarUnidadeDeTrabalho(scanner);
					break;
				}
				case 3 -> {
					listarUnidades();
					break;
				}
				case 4 -> {
					excluirUnidadeDeTrabalho(scanner);
					break;
				}
				default -> {
					this.system = false;
					break;
				}
			}
		}
	}
	
	public void cadastrarUnidadeDeTrabalho(Scanner scanner) {
		
		System.out.print("Descrição da nova unidade de trabalho: ");
		String descricao = scanner.nextLine();
		
		System.out.print("Escreva o endereço: ");
		String endereco = scanner.nextLine();
		
		UnidadeTrabalho ut = new UnidadeTrabalho(descricao,endereco);
		repository.save(ut);
		System.out.println("Unidade de Trabalho Cadastrada com Sucesso!!");
	}
	
	public void atualizarUnidadeDeTrabalho(Scanner scanner) {
		
		System.out.print("Digite o ID da Unidade de Trabalho: ");
		Integer id = scanner.nextInt();
		
		scanner.nextLine();
		
		System.out.print("Descrição da unidade de trabalho: ");
		String desc = scanner.nextLine();
		
		System.out.print("Escreva o endereço: ");
		String endereco = scanner.nextLine();
		
		UnidadeTrabalho ut = new UnidadeTrabalho();
		ut.setId(id);
		ut.setDescricao(desc);
		ut.setEndereco(endereco);
		
		repository.save(ut);
		System.out.println("Unidade de Trabalho Atualizada com Sucesso!!");
	}
	
	public void listarUnidades() {
		Iterable<UnidadeTrabalho> ut = repository.findAll();
		ut.forEach(u -> System.out.println(u));
	}
	
	public void excluirUnidadeDeTrabalho(Scanner scanner) {
		System.out.print("Digite o ID da Unidade de Trabalho: ");
		Integer id = scanner.nextInt();
		scanner.nextLine();
		
		repository.deleteById(id);
		System.out.println("Unidade de Trabalho Excluida com Sucesso!!");
	}
}