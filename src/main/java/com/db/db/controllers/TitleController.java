package com.db.db.controllers;

import com.db.db.dtos.requests.TitleRequestDTO;
import com.db.db.dtos.requests.TitleUpdateDTO;
import com.db.db.dtos.responses.TitleResponseDTO;
import com.db.db.mapper.TitleMapper;
import com.db.db.models.Title;
import com.db.db.models.TitleId;
import com.db.db.repositories.TitleRepository;
import com.db.db.services.interfaces.TitleService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/title")
public class TitleController {
    private final TitleService titleService;
    private final TitleMapper titleMapper;


    @PostMapping
    public ResponseEntity<TitleResponseDTO> create(@RequestBody TitleRequestDTO dto) {
        Title entity = titleMapper.toEntity(dto);
        Title savedEntity = titleService.save(entity);
        TitleResponseDTO response = titleMapper.toResponse(savedEntity);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TitleResponseDTO> readById(@PathVariable("id") TitleId id) {
        Optional<Title> found = titleService.findById(id);
        return found.map(result -> {
            TitleResponseDTO response = titleMapper.toResponse(result);
            return  new ResponseEntity<>(response, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Page<TitleResponseDTO>> readAll(Pageable pageable) {
        Page<Title> found = titleService.findAll(pageable);
        Page<TitleResponseDTO> dto = found.map(titleMapper::toResponse);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TitleResponseDTO> update(@PathVariable("id") TitleId id, @RequestBody TitleUpdateDTO dto) {
        return titleService.findById(id)
                .map(existingEntity -> {
                    titleMapper.updateEntity(dto, existingEntity);
                    Title updatedEntity = titleService.save(existingEntity);
                    TitleResponseDTO response = titleMapper.toResponse(updatedEntity);
                    return new ResponseEntity<>(response, HttpStatus.OK);
                }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") TitleId id) {
        if(!titleService.isExists(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        titleService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
