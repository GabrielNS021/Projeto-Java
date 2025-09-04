package br.mackenzie.webapp.voluntario;

import java.util.List;

import br.mackenzie.webapp.voluntario.Voluntario;
import br.mackenzie.webapp.voluntario.VoluntarioRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoluntarioService {

    @Autowired
    private VoluntarioRepo voluntarioRepo;

    public List<Voluntario> buscarTodosVoluntarios() {
        return (List<Voluntario>) voluntarioRepo.findAll();
    }
}
