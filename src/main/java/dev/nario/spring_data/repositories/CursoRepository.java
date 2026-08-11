package dev.nario.spring_data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.nario.spring_data.entities.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    
}
