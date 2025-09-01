package betel.betelSermons.controllers;

import betel.betelSermons.entity.SermonDTO;
import betel.betelSermons.services.SermonService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sermons")
@AllArgsConstructor
public class SermonController {

    @Autowired
    private final SermonService service;

    @PostMapping
    public ResponseEntity<SermonDTO> create(@Valid @RequestBody SermonDTO dto) {

        SermonDTO created = service.create(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public List<SermonDTO> all(){return service.findAll();}

    @GetMapping("/{id}")
    public ResponseEntity<SermonDTO> one(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SermonDTO> update(@PathVariable Long id, @RequestBody SermonDTO s){
        return ResponseEntity.ok(service.update(id,s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
