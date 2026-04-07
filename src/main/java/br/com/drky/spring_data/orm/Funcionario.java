package br.com.drky.spring_data.orm;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_FUNCIONARIO")
public class Funcionario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String cpf;
	private BigDecimal salario;

	@Column(name = "data_contratacao")
	private LocalDate dataContratacao = LocalDate.now();
	
	@ManyToOne(fetch = FetchType.LAZY)
	private Cargo cargo = new Cargo();
	
	@ManyToMany(fetch = FetchType.LAZY)
	private List<UnidadeTrabalho> unidades = new ArrayList<>();

	public Funcionario() {}

	public Funcionario(String nome, String cpf, BigDecimal salario) {
		super();
		this.nome = nome;
		this.cpf = cpf;
		this.salario = salario;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public BigDecimal getSalario() {
		return salario;
	}

	public void setSalario(BigDecimal salario) {
		this.salario = salario;
	}

	public LocalDate getDataContratacao() {
		return dataContratacao;
	}

	public void setDataContratacao(LocalDate dataContratacao) {
		this.dataContratacao = dataContratacao;
	}

	@Override
	public String toString() {
		return "Funcionario [id=" + this.id + ", nome=" + this.nome + ", cpf=" + this.cpf + ", salario=" + this.salario
				+ ", DataContratacao=" + this.dataContratacao + "]";
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	public List<UnidadeTrabalho> getUnidade() {
		return unidades;
	}

	public void setUnidade(UnidadeTrabalho unidade) {
		this.unidades.add(unidade);
	}

	public void setUnidades(List<UnidadeTrabalho> unidades) {
		this.unidades.addAll(unidades);
	}
}