package cat.itacademy.s04.t02.n02.fruit.controllers;

import cat.itacademy.s04.t02.n02.fruit.dtos.CreateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.dtos.ProviderQuery;
import cat.itacademy.s04.t02.n02.fruit.dtos.UpdateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.services.IProviderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    private final IProviderService service;

    public ProviderController(IProviderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProviderQuery> createProvider(@Valid @RequestBody CreateProviderCommand command) {
        ProviderQuery provider = service.createProvider(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(provider);
    }

    @GetMapping
    public ResponseEntity<List<ProviderQuery>> getAllProviders() {
        List<ProviderQuery> providers = service.getAllProviders();
        return ResponseEntity.ok(providers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProviderQuery> getProviderById(@PathVariable Long id) {
        ProviderQuery response = service.getProviderById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProviderQuery> updateProvider(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProviderCommand command) {
        ProviderQuery provider = service.updateProvider(id, command);
        return ResponseEntity.ok(provider);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvider(@PathVariable Long id) {
        service.deleteProvider(id);
        return ResponseEntity.noContent().build();
    }
}
