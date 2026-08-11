package dev.nario.spring_data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.nario.spring_data.entities.Aula;

public interface AulaRepository extends JpaRepository<Aula, Long> {
    
}
