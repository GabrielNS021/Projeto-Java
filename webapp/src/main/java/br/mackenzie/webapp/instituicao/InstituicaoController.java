package br.mackenzie.webapp.instituicao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/Instituicoes")
class InstituicaoController {

	@Autowired
	private InstituicaoRepo instituicaoRepo;

	@GetMapping
	Iterable<Instituicao> getInstituicoes(
        @RequestParam(required = false) String termo
    ) {
        if (StringUtils.hasText(termo)) {
			return instituicaoRepo.findByTermoIgnoreCase(termo);
		} else {
			return instituicaoRepo.findAll();
		}
	}

	@GetMapping("/{id}")
	Instituicao getInstituicao(@PathVariable long id) {
		return instituicaoRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Instituicao com id " + id + " não encontrada"));
	}

	@PostMapping
	Instituicao createInstituicao(@RequestBody Instituicao p) {
		Instituicao createdInst = instituicaoRepo.save(p);
		return createdInst;
	}

	@PutMapping("/{instituicaoId}")
	Instituicao updateInstituicao(@RequestBody Instituicao instituicaoRequest, @PathVariable long instituicaoId) {
        if (instituicaoRequest.getId() != 0 && instituicaoRequest.getId() != instituicaoId) {
             throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "ID no path ("+instituicaoId+") não coincide com ID no corpo ("+instituicaoRequest.getId()+")");
        }

        instituicaoRequest.setId(instituicaoId);

		return instituicaoRepo.findById(instituicaoId)
            .map(instituicaoExistente -> {
                return instituicaoRepo.save(instituicaoRequest);
            })
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
				"Erro ao alterar dados da Instituicao com id " + instituicaoId + ". Instituição não encontrada."));
	}

	@DeleteMapping("/{id}")
	ResponseEntity<Void> deleteInstituicao(@PathVariable long id) {
        if (!instituicaoRepo.existsById(id)) {
             throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                "Erro ao deletar. Instituicao com id " + id + " não encontrada.");
        }
		instituicaoRepo.deleteById(id);
        return ResponseEntity.noContent().build();
	}
}