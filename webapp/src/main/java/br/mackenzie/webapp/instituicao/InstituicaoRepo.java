package br.mackenzie.webapp.instituicao;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface InstituicaoRepo extends CrudRepository<Instituicao, Long> {

    @Query("SELECT i FROM Instituicao i WHERE " +
           "LOWER(i.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(i.email) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Instituicao> findByTermoIgnoreCase(@Param("termo") String termo);


}