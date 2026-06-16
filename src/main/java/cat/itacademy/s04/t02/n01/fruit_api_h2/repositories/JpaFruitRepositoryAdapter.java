package cat.itacademy.s04.t02.n01.fruit_api_h2.repositories;

import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("!inmemory")
public class JpaFruitRepositoryAdapter implements FruitRepository {

    private final IFruitRepository jpaRepository;

    @Autowired
    public JpaFruitRepositoryAdapter(IFruitRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Fruit save(Fruit fruit) {
        return jpaRepository.save(fruit);
    }

    @Override
    public Optional<Fruit> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Fruit> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
