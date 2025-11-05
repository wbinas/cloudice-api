package com.sorveteria.cloudice.service;

import com.sorveteria.cloudice.model.Sorvete;
import com.sorveteria.cloudice.repository.SorveteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SorveteService {

    @Autowired  // Spring injeta automaticamente!
    private SorveteRepository repository;

    // CREATE - Criar sorvete
    public Sorvete criarSorvete(Sorvete sorvete) {
        return repository.save(sorvete);
    }

    // READ - Listar todos
    public List<Sorvete> listarTodos() {
        return repository.findAll();
    }

    // READ - Buscar por ID
    public Optional<Sorvete> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // READ - Buscar por sabor
    public List<Sorvete> buscarPorSabor(String sabor) {
        return repository.findBySabor(sabor);
    }

    // READ - Buscar em estoque
    public List<Sorvete> buscarEmEstoque() {
        return repository.findByEmEstoque(true);
    }

    // UPDATE - Atualizar sorvete
    public Sorvete atualizarSorvete(Long id, Sorvete sorveteAtualizado) {
        Optional<Sorvete> sorveteExistente = repository.findById(id);

        if (sorveteExistente.isPresent()) {
            Sorvete sorvete = sorveteExistente.get();
            sorvete.setSabor(sorveteAtualizado.getSabor());
            sorvete.setPreco(sorveteAtualizado.getPreco());
            sorvete.setDescricao(sorveteAtualizado.getDescricao());
            sorvete.setEmEstoque(sorveteAtualizado.getEmEstoque());
            sorvete.setImagemUrl(sorveteAtualizado.getImagemUrl()); 
            return repository.save(sorvete);
        }

        return null;  // Ou lançar exceção
    }

    // DELETE - Deletar sorvete
    public boolean deletarSorvete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // Método extra: Buscar por faixa de preço
    public List<Sorvete> buscarPorFaixaDePreco(Double min, Double max) {
        return repository.findByPrecoBetween(min, max);
    }
}
