package cat.itacademy.s04.t02.n02.fruit.services;

import cat.itacademy.s04.t02.n02.fruit.dtos.CreateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.dtos.ProviderQuery;
import cat.itacademy.s04.t02.n02.fruit.dtos.UpdateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.exceptions.ProviderNotFoundException;
import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import cat.itacademy.s04.t02.n02.fruit.repositories.ProviderRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProviderService implements IProviderService {

    private final ProviderRepository repository;

    public ProviderService(ProviderRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProviderQuery createProvider(CreateProviderCommand command) {
        if (repository.existsByName(command.getName())) {
            throw new RuntimeException("Provider with name '" + command.getName() + "' already exists");
        }
        Provider provider = new Provider(command.getName(), command.getCountry());
        Provider saved = repository.save(provider);
        return toQuery(saved);
    }

    @Override
    public ProviderQuery getProviderById(Long id) {
        Provider provider = repository.findById(id)
                .orElseThrow( () -> new ProviderNotFoundException(id));

        return new ProviderQuery(
                provider.getId(),
                provider.getName(),
                provider.getCountry()
        );
    }

    @Override
    public List<ProviderQuery> getAllProviders() {
        return repository.findAll().stream().map(this::toQuery).toList();
    }

    @Override
    public ProviderQuery updateProvider(Long id, UpdateProviderCommand command) {
        Provider provider = repository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException(id));

        if (!provider.getName().equals(command.getName()) && repository.existsByName(command.getName())) {
            throw new RuntimeException("Provider with name '" + command.getName() + "' already exists");
        }

        provider.setName(command.getName());
        provider.setCountry(command.getCountry());
        Provider updated = repository.save(provider);
        return toQuery(updated);
    }

    @Override
    public void deleteProvider(Long id) {
        if (!repository.findById(id).isPresent()) {
            throw new ProviderNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private ProviderQuery toQuery(Provider provider) {
        return new ProviderQuery(provider.getId(), provider.getName(), provider.getCountry());
    }
}
