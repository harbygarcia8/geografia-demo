package com.asys.demo.api;

import com.asys.demo.persistencia.entidades.PaisEntity;
import com.asys.demo.servicios.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pais")
public class PaisController {

    private final PaisService paisService;


    @Autowired
    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    public ResponseEntity<List<PaisEntity>> listarPaises() {
        return ResponseEntity.ok(paisService.findAll());
    }

    @PostMapping
    public ResponseEntity<PaisEntity> create(@RequestBody PaisEntity pais){
        return ResponseEntity.ok(paisService.save(pais));
    }

    @GetMapping("/{idPais}")
    public ResponseEntity<Optional<PaisEntity>> obtenerPais(@PathVariable Long idPais) {
        System.out.println(idPais);
        return ResponseEntity.ok(paisService.findById(idPais));
    }

    @DeleteMapping("/{idPais}")
    public ResponseEntity eliminarPais(@PathVariable Long idPais) {
        paisService.deleteById(idPais);
        return ResponseEntity.ok().build();
    }

}
