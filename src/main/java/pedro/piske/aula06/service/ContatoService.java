package pedro.piske.aula06.service;

import pedro.piske.aula06.model.Contato;
import pedro.piske.aula06.repository.ContatoRepository;
import pedro.piske.aula06.repository.ContatoNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {

    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNotFoundException(id));
    }

    public Contato criar(Contato contato) {
        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato contatoAtualizado) {
        Contato contatoExistente = buscarPorId(id);

        contatoExistente.setNome(contatoAtualizado.getNome());
        contatoExistente.setEmail(contatoAtualizado.getEmail());
        contatoExistente.setTelefone(contatoAtualizado.getTelefone());

        return repository.save(contatoExistente);
    }

    public void deletar(Long id) {
        Contato contato = buscarPorId(id);
        repository.delete(contato);
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}