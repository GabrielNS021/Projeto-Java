package br.mackenzie.webapp.voluntario;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import br.mackenzie.webapp.projeto.ProjetoRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
class VoluntarioController {

    @Autowired
    private VoluntarioRepo voluntarioRepo;

    @Autowired
    private ProjetoRepo projetoRepo;

    @GetMapping("/api/voluntarios")
    Iterable<Voluntario> getVoluntarios() {
        return voluntarioRepo.findAll();
    }

    @GetMapping("/api/voluntarios/{id}")
    Optional<Voluntario> getVoluntario(@PathVariable long id) {
        Optional<Voluntario> opt = voluntarioRepo.findById(id);
        if (opt.isPresent()) {
            return opt;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Voluntário com id " + id + " não encontrado");
    }

    @GetMapping("/api/voluntarios/buscar")
    public List<Voluntario> buscarVoluntarios(@RequestParam String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return List.of();
        }
        return voluntarioRepo.searchByTerm(termo);
    }

    @PostMapping("/api/voluntarios/login")
    public Voluntario loginComCpf(@RequestBody Map<String, String> payload) {
        String cpf = payload.get("cpf");
        if (cpf == null || cpf.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CPF não fornecido");
        }

        return voluntarioRepo.findByCpf(cpf)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voluntário não encontrado com o CPF: " + cpf));
    }

    @PostMapping("/api/voluntarios")
    Voluntario createVoluntario(@RequestBody Voluntario v) {
        return voluntarioRepo.save(v);
    }

    @PutMapping("/api/voluntarios/{voluntarioId}")
    Optional<Voluntario> updateVoluntario(@RequestBody Voluntario voluntarioRequest, @PathVariable long voluntarioId) {
        Optional<Voluntario> opt = voluntarioRepo.findById(voluntarioId);
        if (opt.isPresent()) {
            if (voluntarioRequest.getId() == voluntarioId) {
                voluntarioRepo.save(voluntarioRequest);
                return Optional.of(voluntarioRequest);
            } else {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "O ID do voluntário no corpo da requisição (" + voluntarioRequest.getId()
                        + ") não corresponde ao ID na URL (" + voluntarioId + ").");
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Erro ao alterar dados do voluntário com id " + voluntarioId + ". Voluntário não encontrado.");
    }

    @DeleteMapping("/api/voluntarios/{id}")
    void deleteVoluntario(@PathVariable long id) {
        if (voluntarioRepo.existsById(id)) {
            voluntarioRepo.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Erro ao apagar voluntário com id " + id + ". Voluntário não encontrado.");
        }
    }
}
