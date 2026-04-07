package br.com.drky.spring_data.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import br.com.drky.spring_data.orm.Funcionario;
import br.com.drky.spring_data.orm.FuncionarioProjecao;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer>, JpaSpecificationExecutor<Funcionario> {
	
	List<Funcionario> findByNome(String nome);
	
	@Query("SELECT f FROM Funcionario f WHERE f.nome = :nome AND f.salario >= :salario AND f.dataContratacao = :data")
	List<Funcionario> findNomeSalarioDataContratacao(String nome, BigDecimal salario, LocalDate data);
	
	@Query(value = "SELECT * FROM TB_FUNCIONARIO WHERE DATA_CONTRATACAO >= :data", nativeQuery = true)
	List<Funcionario> findByDataContratacao(LocalDate data);
	
	@Query(value = "SELECT ID, NOME, SALARIO FROM TB_FUNCIONARIO", nativeQuery = true)
	List<FuncionarioProjecao> GetFuncionarioIdNomeSalario();
}