package br.mackenzie.webapp.dashboard;

import br.mackenzie.webapp.projeto.ProjetoRepo;
import br.mackenzie.webapp.voluntario.VoluntarioRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private VoluntarioRepo voluntarioRepo;

    @Autowired
    private ProjetoRepo projetoRepo;

    @GetMapping
    public Map<String, Long> getDashboardData() {
        long voluntarios = voluntarioRepo.count();
        long projetos = projetoRepo.count();

        Map<String, Long> response = new HashMap<>();
        response.put("voluntarios", voluntarios);
        response.put("projetos", projetos);

        return response;
    }
}
