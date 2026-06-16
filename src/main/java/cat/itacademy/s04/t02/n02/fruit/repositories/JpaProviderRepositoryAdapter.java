package cat.itacademy.s04.t02.n02.fruit.repositories;

import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
@Profile("!inmemory")
public class JpaProviderRepositoryAdapter implements ProviderRepository {

    private final IProviderJpaRepository jpaRepository;

    public JpaProviderRepositoryAdapter(IProviderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Provider save(Provider provider) {
        return jpaRepository.save(provider);
    }

    @Override
    public Optional<Provider> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Provider> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByNameIgnoreCase(name);
    }
}
