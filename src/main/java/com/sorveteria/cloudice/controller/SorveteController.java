package com.sorveteria.cloudice.controller;

import com.sorveteria.cloudice.model.Sorvete;
import com.sorveteria.cloudice.service.SorveteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController  // Diz que isso é um controller REST
@RequestMapping("/api/sorvetes")  // URL base: /api/sorvetes
@CrossOrigin(origins = {
    "http://localhost:4200",
    "http://sorveteria-cloudice-frontend.s3-website.us-east-2.amazonaws.com"
})
public class SorveteController {

    @Autowired
    private SorveteService service;

    // GET /api/sorvetes - Listar todos
    @GetMapping
    public ResponseEntity<List<Sorvete>> listarTodos() {
        List<Sorvete> sorvetes = service.listarTodos();
        return ResponseEntity.ok(sorvetes);
    }

    // GET /api/sorvetes/{id} - Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Sorvete> buscarPorId(@PathVariable Long id) {
        Optional<Sorvete> sorvete = service.buscarPorId(id);

        if (sorvete.isPresent()) {
            return ResponseEntity.ok(sorvete.get());
        }

        return ResponseEntity.notFound().build();
    }

    // POST /api/sorvetes - Criar novo sorvete
    @PostMapping
    public ResponseEntity<Sorvete> criarSorvete(@RequestBody Sorvete sorvete) {
        Sorvete novoSorvete = service.criarSorvete(sorvete);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoSorvete);
    }

    // PUT /api/sorvetes/{id} - Atualizar sorvete
    @PutMapping("/{id}")
    public ResponseEntity<Sorvete> atualizarSorvete(
            @PathVariable Long id,
            @RequestBody Sorvete sorvete) {

        Sorvete sorveteAtualizado = service.atualizarSorvete(id, sorvete);

        if (sorveteAtualizado != null) {
            return ResponseEntity.ok(sorveteAtualizado);
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE /api/sorvetes/{id} - Deletar sorvete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSorvete(@PathVariable Long id) {
        boolean deletado = service.deletarSorvete(id);

        if (deletado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // GET /api/sorvetes/estoque - Listar em estoque
    @GetMapping("/estoque")
    public ResponseEntity<List<Sorvete>> listarEmEstoque() {
        List<Sorvete> sorvetes = service.buscarEmEstoque();
        return ResponseEntity.ok(sorvetes);
    }

    // GET /api/sorvetes/preco?min=X&max=Y - Buscar por faixa de preço
    @GetMapping("/preco")
    public ResponseEntity<List<Sorvete>> buscarPorPreco(
            @RequestParam Double min,
            @RequestParam Double max) {

        List<Sorvete> sorvetes = service.buscarPorFaixaDePreco(min, max);
        return ResponseEntity.ok(sorvetes);
    }
}
