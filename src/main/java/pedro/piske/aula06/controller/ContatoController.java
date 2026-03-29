package pedro.piske.aula06.controller;

import pedro.piske.aula06.model.Contato;
import pedro.piske.aula06.service.ContatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contatos")
@Tag(name = "Contatos", description = "API para gerenciamento de contatos")
public class ContatoController {

    private final ContatoService service;

    public ContatoController(ContatoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos os contatos")
    public ResponseEntity<List<Contato>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um contato pelo ID")
    public ResponseEntity<Contato> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/pesquisa")
    @Operation(summary = "Pesquisa contatos por nome")
    public ResponseEntity<List<Contato>> pesquisarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(service.pesquisarPorNome(nome));
    }

    @PostMapping
    @Operation(summary = "Cria um novo contato")
    public ResponseEntity<Contato> criar(@RequestBody Contato contato) {
        Contato novoContato = service.criar(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoContato);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um contato existente")
    public ResponseEntity<Contato> atualizar(@PathVariable Long id, @RequestBody Contato contato) {
        return ResponseEntity.ok(service.atualizar(id, contato));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta um contato pelo ID")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}