package com.projeto.sistemaautomotivo.controller;

import com.projeto.sistemaautomotivo.model.Veiculo;
import com.projeto.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoRepository repository;

    @GetMapping
    public List<Veiculo> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
        return repository.save(veiculo);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo detalhes) {
        return repository.findById(id).map(v -> {
            v.setModelo(detalhes.getModelo());
            v.setMarca(detalhes.getMarca());
            v.setAno(detalhes.getAno());
            v.setCor(detalhes.getCor());
            v.setPreco(detalhes.getPreco());
            v.setQuilometragem(detalhes.getQuilometragem());
            v.setStatus(detalhes.getStatus());
            return repository.save(v);
        }).orElseThrow(() -> new RuntimeException("Veículo não encontrado com id: " + id));
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        repository.deleteById(id);
        return "Veículo com id " + id + " removido com sucesso!";
    }
}