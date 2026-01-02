package com.example.web;

import com.example.entities.Client;
import com.example.repositories.ClientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
public class ClientRestController {

    private final ClientRepository clientRepository;

    public ClientRestController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // GET /api/clients
    @GetMapping
    public List<Client> all() {
        return clientRepository.findAll();
    }

    // GET /api/clients/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Client> byId(@PathVariable Long id) {
        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<Client> create(@RequestBody Client c) {
        // sécurité: forcer création
        c.setId(null);

        Client saved = clientRepository.save(c);

        // 201 Created + Location header
        return ResponseEntity.created(URI.create("/api/clients/" + saved.getId()))
                .body(saved);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable Long id, @RequestBody Client c) {
        return clientRepository.findById(id).map(existing -> {
            existing.setNom(c.getNom());
            existing.setPrenom(c.getPrenom());
            existing.setEmail(c.getEmail());
            existing.setTelephone(c.getTelephone());
            return ResponseEntity.ok(clientRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!clientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        clientRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
