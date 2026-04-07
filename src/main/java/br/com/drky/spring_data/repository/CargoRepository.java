package br.com.drky.spring_data.repository;

import org.springframework.data.repository.CrudRepository;

import br.com.drky.spring_data.orm.Cargo;

public interface CargoRepository extends CrudRepository<Cargo, Integer> {}