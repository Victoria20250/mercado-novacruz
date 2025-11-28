package br.edu.ifrn.mercadonovacruz.persistencia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Venda;
import java.util.List;

public interface VendaRepository extends JpaRepository<Venda, Long> {
    // Busca as vendas de um usuário específico, da mais recente para a mais antiga
    List<Venda> findByUsuarioIdOrderByDataHoraDesc(Long usuarioId);
}