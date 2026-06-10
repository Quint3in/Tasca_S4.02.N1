package cat.itacademy.s04.t02.n01.fruit_api_h2.repositories;

import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;

import java.util.List;
import java.util.Optional;

public interface FruitRepository {
    Fruit save(Fruit fruit);
    Optional<Fruit> findById(Long id);
    List<Fruit> findAll();
    void deleteById(Long id);
}
