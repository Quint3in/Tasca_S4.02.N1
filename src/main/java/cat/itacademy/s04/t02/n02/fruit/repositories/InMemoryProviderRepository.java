package cat.itacademy.s04.t02.n02.fruit.repositories;

import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@Profile("inmemory")
public class InMemoryProviderRepository implements ProviderRepository {

    private final ConcurrentHashMap<Long, Provider> providers = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Provider save(Provider provider) {
        if (provider.getId() == null) {
            provider.setId(idGenerator.getAndIncrement());
        }
        providers.put(provider.getId(), provider);
        return provider;
    }

    @Override
    public Optional<Provider> findById(Long id) {
        return Optional.ofNullable(providers.get(id));
    }

    @Override
    public List<Provider> findAll() {
        return List.copyOf(providers.values());
    }

    @Override
    public void deleteById(Long id) {
        providers.remove(id);
    }

    @Override
    public boolean existsByName(String name) {
        return providers.values().stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(name));
    }
}
