package br.mackenzie.webapp.telaInscriçao;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
class telaInscricaoController {

	@Autowired
	private telaInscricaoRepo telaInscricaoRepo;

	public telaInscricaoController() {

	}

	@GetMapping("/api/inscricoes")
	Iterable<telaInscricao> getinscricoes(@RequestParam Optional<Long> ProjetoId) {

		return telaInscricaoRepo.findAll();

	}

	@GetMapping("/api/inscricoes/{id}")
	Optional<telaInscricao> getinscricoes(@PathVariable long id) {
		return telaInscricaoRepo.findById(id);
	}
	
	@GetMapping("/api/inscricoes/buscar")
    public List<telaInscricao> buscarInscricao(@RequestParam String termo) {
         if (termo == null || termo.trim().isEmpty()) {
             return new ArrayList<>();
         }
         return telaInscricaoRepo.searchByTerm(termo);
     }

	@PostMapping("/api/inscricoes")
	telaInscricao createtelaInscricao(@RequestBody telaInscricao p) {
		telaInscricao createdinscricao = telaInscricaoRepo.save(p);
		return createdinscricao;
	}

	@PutMapping("/api/inscricoes/{telaInscricaoId}")
	Optional<telaInscricao> updatetelaInscricao(@RequestBody telaInscricao telaInscricaoRequest, @PathVariable long telaInscricaoId) {
		Optional<telaInscricao> opt = telaInscricaoRepo.findById(telaInscricaoId);
		if (opt.isPresent()) {
			if (telaInscricaoRequest.getId() == telaInscricaoId) {
				telaInscricaoRepo.save(telaInscricaoRequest);
				return opt;
			}
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND,
				"Erro ao alterar dados da inscricao com id " + telaInscricaoId);
	}

	@DeleteMapping(value = "/api/inscricoes/{id}")
	void deletetelaInscricao(@PathVariable long id) {
		telaInscricaoRepo.deleteById(id);
	}
}
