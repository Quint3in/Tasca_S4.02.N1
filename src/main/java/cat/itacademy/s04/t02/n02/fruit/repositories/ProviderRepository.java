package cat.itacademy.s04.t02.n02.fruit.repositories;

import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import java.util.Optional;
import java.util.List;

public interface ProviderRepository {
    Provider save(Provider provider);
    Optional<Provider> findById(Long id);
    List<Provider> findAll();
    void deleteById(Long id);
    boolean existsByName(String name);
}
