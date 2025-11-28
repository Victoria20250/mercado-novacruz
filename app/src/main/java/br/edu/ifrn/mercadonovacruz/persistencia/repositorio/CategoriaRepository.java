package br.edu.ifrn.mercadonovacruz.persistencia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}