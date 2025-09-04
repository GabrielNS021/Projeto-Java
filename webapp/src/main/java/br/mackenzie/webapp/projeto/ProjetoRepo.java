package br.mackenzie.webapp.projeto;

import java.util.List;
import java.util.Optional; 
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface ProjetoRepo extends CrudRepository<Projeto, Long> {

    @Query("SELECT p FROM Projeto p WHERE " +
           "LOWER(p.nomeProjeto) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(p.email) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(p.descricao) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Projeto> searchByTerm(@Param("termo") String termo);


    Optional<Projeto> findByEmail(String email);

}