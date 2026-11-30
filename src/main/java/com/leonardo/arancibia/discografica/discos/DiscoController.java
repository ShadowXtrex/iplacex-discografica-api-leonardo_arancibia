package com.leonardo.arancibia.discografica.discos;

import com.leonardo.arancibia.discografica.artistas.IArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DiscoController {

    @Autowired
    private IDiscoRepository discoRepository;

    @Autowired
    private IArtistaRepository artistaRepository;

    @PostMapping(value = "/disco", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandlePostDiscoRequest(@RequestBody Disco disco) {
        try {
            // Validación: Comprobar si el artista existe antes de agregar el disco
            if (!artistaRepository.existsById(disco.idArtista)) {
                return new ResponseEntity<>("Error: El artista con ID " + disco.idArtista + " no existe.", HttpStatus.BAD_REQUEST);
            }
            
            Disco nuevoDisco = discoRepository.save(disco);
            return new ResponseEntity<>(nuevoDisco, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el disco", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/discos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosRequest() {
        try {
            List<Disco> discos = discoRepository.findAll();
            return new ResponseEntity<>(discos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/disco/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> HandleGetDiscoRequest(@PathVariable("id") String id) {
        try {
            Optional<Disco> disco = discoRepository.findById(id);
            if (disco.isPresent()) {
                return new ResponseEntity<>(disco.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Disco no encontrado", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error al obtener el disco", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/artista/{id}/discos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Disco>> HandleGetDiscosByArtistaRequest(@PathVariable("id") String idArtista) {
        try {
            List<Disco> discos = discoRepository.findDiscosByIdArtista(idArtista);
            return new ResponseEntity<>(discos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}