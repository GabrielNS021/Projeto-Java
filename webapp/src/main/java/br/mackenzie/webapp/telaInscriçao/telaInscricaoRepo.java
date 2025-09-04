package br.mackenzie.webapp.telaInscriçao;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;


public interface telaInscricaoRepo extends CrudRepository<telaInscricao, Long> {
       @Query("SELECT p FROM telaInscricao p WHERE " +
            "LOWER(p.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
            "LOWER(p.projeto) LIKE LOWER(CONCAT('%', :termo, '%'))")
     List<telaInscricao> searchByTerm(@Param("termo") String termo);
}