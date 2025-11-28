package br.edu.ifrn.mercadonovacruz.persistencia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Produto;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Novo método para filtrar
    List<Produto> findByCategoriaId(Long categoriaId);
}