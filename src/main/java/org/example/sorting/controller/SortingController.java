package org.example.sorting.controller;


import org.example.sorting.Model.DataSet;
import org.example.sorting.Services.SortingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SortingController {

    private final SortingService sortingService;

    @Autowired
    public SortingController(SortingService sortingService) {
        this.sortingService = sortingService;
    }

    // --------- Sorting endpoint ----------
    @PostMapping("/sort/{algorithm}")
    public ResponseEntity<?> sort(@PathVariable String algorithm, @RequestBody DataSet data) {
        try {
            List<Integer> sorted = sortingService.sort(data.getNumbers(), algorithm);
            return ResponseEntity.ok(sorted);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
        }
    }

    //Simple CRUD for DataSet (in-memory)
    @PostMapping("/datasets")
    public ResponseEntity<DataSet> create(@RequestBody DataSet data) {
        DataSet saved = sortingService.createDataSet(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/datasets")
    public ResponseEntity<List<DataSet>> list() {
        return ResponseEntity.ok(sortingService.listAll());
    }

    @GetMapping("/datasets/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return sortingService.getDataSet(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dataset not found"));
    }

    @PutMapping("/datasets/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DataSet data) {
        return sortingService.updateDataSet(id, data)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dataset not found"));
    }

    @DeleteMapping("/datasets/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean deleted = sortingService.deleteDataSet(id);
        if (deleted) return ResponseEntity.noContent().build();
        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dataset not found");
    }
}

