package com.example.web;

import com.example.entities.Chambre;
import com.example.repositories.ChambreRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chambres")
@CrossOrigin("*")
public class ChambreRestController {

    private final ChambreRepository chambreRepository;

    public ChambreRestController(ChambreRepository chambreRepository) {
        this.chambreRepository = chambreRepository;
    }

    // 🔹 GET all chambres
    @GetMapping
    public List<Chambre> getAll() {
        return chambreRepository.findAll();
    }

    // 🔹 GET chambre by id
    @GetMapping("/{id}")
    public ResponseEntity<Chambre> getById(@PathVariable Long id) {
        return chambreRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 CREATE chambre
    @PostMapping
    public ResponseEntity<Chambre> create(@RequestBody Chambre chambre) {
        return ResponseEntity.ok(chambreRepository.save(chambre));
    }

    // 🔹 UPDATE chambre
    @PutMapping("/{id}")
    public ResponseEntity<Chambre> update(@PathVariable Long id,
                                          @RequestBody Chambre chambre) {
        return chambreRepository.findById(id).map(existing -> {
            existing.setType(chambre.getType());
            existing.setPrix(chambre.getPrix());
            existing.setDisponible(chambre.getDisponible());
            return ResponseEntity.ok(chambreRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 🔹 DELETE chambre
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!chambreRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        chambreRepository.deleteById(id);
        return ResponseEntity.ok("Chambre supprimée avec succès (id=" + id + ")");
    }
}
