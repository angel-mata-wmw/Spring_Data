package br.com.drky.spring_data;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.drky.spring_data.service.CargoService;
import br.com.drky.spring_data.service.FuncionarioService;
import br.com.drky.spring_data.service.RelatorioFuncionarioDinamico;
import br.com.drky.spring_data.service.RelatorioService;
import br.com.drky.spring_data.service.UnidadeTrabalhoService;

@SpringBootApplication
public class SpringDataApplication implements CommandLineRunner {

	private CargoService cs;
	private FuncionarioService fs;
	private UnidadeTrabalhoService uts;
	private RelatorioService rs;
	private RelatorioFuncionarioDinamico rfd;
	private Boolean system = true;
	
	public SpringDataApplication(CargoService cs, FuncionarioService fs, UnidadeTrabalhoService uts, RelatorioService rs, RelatorioFuncionarioDinamico rfd) {
		this.cs = cs;
		this.fs = fs;
		this.uts = uts;
		this.rs = rs;
		this.rfd = rfd;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(SpringDataApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner scanner = new Scanner(System.in);
		
		while(this.system) {
			System.out.println("\n0 - Voltar");
			System.out.println("1 - Cargo");
			System.out.println("2 - Funcionario");
			System.out.println("3 - Unidade de Trabalho");
			System.out.println("4 - Relatorio");
			System.out.println("5 - Relatorio dinâmico");
			System.out.print("Selecione uma das opçoes: ");
			int opt = scanner.nextInt();
			scanner.nextLine();
			
			switch (opt) {
				case 1 -> {
					cs.inicio(scanner);
					break;
				}
				case 2 -> {
					fs.inicio(scanner);
					break;
				}
				case 3 -> {
					uts.inicio(scanner);
					break;
				}
				case 4 -> {
					rs.inicio(scanner);
					break;
				}
				case 5 -> {
					rfd.inicio(scanner);
					break;
				}
				default -> {
					this.system = false;
					System.out.println("Saindo do sistema");
					break;
				}
			}
		}
		scanner.close();
	}
}