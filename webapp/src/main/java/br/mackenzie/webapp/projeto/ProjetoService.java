package  br.mackenzie.webapp.projeto; 

import java.util.List;

import  br.mackenzie.webapp.projeto.Projeto; 
import  br.mackenzie.webapp.projeto.ProjetoRepo; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepo projetoRepo;

    public List<Projeto> buscarTodosProjetos() {
        return (List<Projeto>) projetoRepo.findAll();
    }
}
