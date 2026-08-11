package dev.nario.spring_data.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.nario.spring_data.entities.Instrutor;

public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {
    public List<Instrutor> findByNomeContaining(String nome);
}
