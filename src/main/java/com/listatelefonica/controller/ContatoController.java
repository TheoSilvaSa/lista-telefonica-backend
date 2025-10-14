package com.listatelefonica.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.listatelefonica.dto.ContatoRequestDTO;
import com.listatelefonica.dto.ContatoResponseDTO;
import com.listatelefonica.service.ContatoService;

@RestController
@RequestMapping("/api/contatos")
@CrossOrigin(origins = "http://localhost:4200")
public class ContatoController {

    private final ContatoService contatoService;

    @Autowired
    public ContatoController(ContatoService contatoService) {
        this.contatoService = contatoService;
    }

    @GetMapping
    public ResponseEntity<List<ContatoResponseDTO>> getAllContatos() {
        return ResponseEntity.ok(contatoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContatoResponseDTO> getContatoById(@PathVariable Long id) {
        return ResponseEntity.ok(contatoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ContatoResponseDTO> createContato(@RequestBody ContatoRequestDTO contatoRequestDTO) {
        ContatoResponseDTO createdContato = contatoService.create(contatoRequestDTO);
        return new ResponseEntity<>(createdContato, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContatoResponseDTO> updateContato(@PathVariable Long id, @RequestBody ContatoRequestDTO contatoRequestDTO) {
        return ResponseEntity.ok(contatoService.update(id, contatoRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContato(@PathVariable Long id) {
        contatoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
