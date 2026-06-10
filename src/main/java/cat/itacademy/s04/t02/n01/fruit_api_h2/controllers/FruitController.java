package cat.itacademy.s04.t02.n01.fruit_api_h2.controllers;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.services.IFruitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/fruits")
public class FruitController {

    private final IFruitService fruitService;

    public FruitController(IFruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping
    public ResponseEntity<FruitQuery> createFruit(@Valid @RequestBody CreateFruitCommand request) {
        FruitQuery response = fruitService.createFruit(request);
        return ResponseEntity
                .created(URI.create("/fruits/" + response.id()))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FruitQuery> getFruitById(@PathVariable Long id) {
        FruitQuery response = fruitService.getFruitById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<FruitListQuery> getFruits() {
        FruitListQuery response = fruitService.getFruits();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FruitQuery> updateFruit(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFruitCommand request
    ) {
        FruitQuery response = fruitService.updateFruit(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFruit(@PathVariable Long id) {
        fruitService.deleteFruit(id);
        return ResponseEntity.noContent().build();
    }
}
