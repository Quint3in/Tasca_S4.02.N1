package cat.itacademy.s04.t02.n01.fruit_api_h2.repositories;

import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@Profile("inmemory")
public class InMemoryFruitRepository implements FruitRepository {

    private final Map<Long, Fruit> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public InMemoryFruitRepository() {
    }

    @Override
    public Fruit save(Fruit fruit) {
        Long id = fruit.getId();
        if (id == null) {
            id = idGenerator.incrementAndGet();
        }
        Fruit toStore = new Fruit(id, fruit.getName(), fruit.getWeightInKilos(), fruit.getProvider());
        store.put(id, toStore);
        return toStore;
    }

    @Override
    public Optional<Fruit> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Fruit> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
