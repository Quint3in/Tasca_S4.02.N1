package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitValidationException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repositories.FruitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FruitService implements IFruitService {

    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @Override
    public FruitQuery createFruit(CreateFruitCommand request) {
        if (request == null) {
            throw new FruitValidationException("New fruit cannot be null.");
        }

        Fruit fruit = new Fruit(request.name(), request.weightInKilos());
        Fruit savedFruit = fruitRepository.save(fruit);

        return new FruitQuery(
                savedFruit.getId(),
                savedFruit.getName(),
                savedFruit.getWeightInKilos()
        );
    }

    @Override
    public FruitQuery getFruitById(Long id) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException("Fruit not found with id: " + id));

        return new FruitQuery(
                fruit.getId(),
                fruit.getName(),
                fruit.getWeightInKilos()
        );
    }

    @Override
    public FruitListQuery getFruits() {
        List<Fruit> fruits = fruitRepository.findAll();
        List<FruitQuery> fruitResponses = fruits.stream()
                .map(fruit -> new FruitQuery(
                        fruit.getId(),
                        fruit.getName(),
                        fruit.getWeightInKilos()
                ))
                .toList();

        return new FruitListQuery(fruitResponses, fruitResponses.size());
    }

    @Override
    public FruitQuery updateFruit(Long id, UpdateFruitCommand request) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException("Fruit not found with id: " + id));

        fruit.setName(request.name());
        fruit.setWeightInKilos(request.weightInKilos());

        Fruit updatedFruit = fruitRepository.save(fruit);

        return new FruitQuery(
                updatedFruit.getId(),
                updatedFruit.getName(),
                updatedFruit.getWeightInKilos()
        );
    }

    @Override
    public void deleteFruit(Long id) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException("Fruit not found with id: " + id));

        fruitRepository.deleteById(id);
    }
}
