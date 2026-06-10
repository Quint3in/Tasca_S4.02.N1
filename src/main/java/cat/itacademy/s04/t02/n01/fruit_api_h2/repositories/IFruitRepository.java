package cat.itacademy.s04.t02.n01.fruit_api_h2.repositories;

import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFruitRepository extends JpaRepository<Fruit, Long> {
}
