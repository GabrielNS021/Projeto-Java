package br.mackenzie.webapp.projeto;

import br.mackenzie.webapp.voluntario.Voluntario;
import br.mackenzie.webapp.voluntario.VoluntarioRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoRepo projetoRepo;

    @Autowired
    private VoluntarioRepo voluntarioRepo;

    @GetMapping
    public Iterable<Projeto> getProjetos() {
        return projetoRepo.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Projeto> getProjeto(@PathVariable long id) {
        return projetoRepo.findById(id)
                .or(() -> { throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Projeto com id " + id + " não encontrado"); });
    }

    @GetMapping("/buscar")
    public List<Projeto> buscarProjetos(@RequestParam String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return List.of();
        }
        return projetoRepo.searchByTerm(termo);
    }

    @PostMapping("/login")
    public Projeto loginComEmail(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email não fornecido");
        }
        return projetoRepo.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Projeto não encontrado com o email: " + email));
    }

    @PostMapping
    public Projeto createProjeto(@RequestBody Projeto p) {
        return projetoRepo.save(p);
    }

    @PutMapping("/{projetoId}")
    public Optional<Projeto> updateProjeto(@RequestBody Projeto projetoRequest, @PathVariable long projetoId) {
        Optional<Projeto> opt = projetoRepo.findById(projetoId);
        if (opt.isPresent()) {
            if (projetoRequest.getId() == projetoId) {
                projetoRepo.save(projetoRequest);
                return Optional.of(projetoRequest);
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O ID do projeto no corpo da requisição (" + projetoRequest.getId()
                    + ") não corresponde ao ID na URL (" + projetoId + ").");
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Erro ao alterar dados do projeto com id " + projetoId + ". Projeto não encontrado.");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProjeto(@PathVariable long id) {
        if (projetoRepo.existsById(id)) {
            projetoRepo.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Erro ao apagar projeto com id " + id + ". Projeto não encontrado.");
        }
    }

    @GetMapping("/me")
    public Projeto getMeuProjeto(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário não autenticado.");
        }
        String email = authentication.getName();
        return projetoRepo.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Projeto não encontrado para o usuário: " + email));
    }

    @PostMapping("/{projetoId}/inscrever")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void inscreverVoluntario(@PathVariable long projetoId, @RequestBody Map<String, Long> payload) {
        Long volunteerId = payload.get("volunteerId");
        if (volunteerId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "volunteerId não fornecido");
        }
        Projeto projeto = projetoRepo.findById(projetoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Projeto não encontrado: " + projetoId));
        Voluntario voluntario = voluntarioRepo.findById(volunteerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voluntário não encontrado: " + volunteerId));
        projeto.getVoluntarios().add(voluntario);
        voluntario.getProjetosInscritos().add(projeto);
        voluntarioRepo.save(voluntario);
    }
}
