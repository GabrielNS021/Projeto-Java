package br.mackenzie.webapp.voluntario;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface VoluntarioRepo extends CrudRepository<Voluntario, Long> {

    @Query("SELECT v FROM Voluntario v WHERE " +
           "LOWER(v.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(v.email) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(v.cpf) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Voluntario> searchByTerm(@Param("termo") String termo);

    Optional<Voluntario> findByCpf(String cpf);
    Optional<Voluntario> findByEmail(String email);
}
