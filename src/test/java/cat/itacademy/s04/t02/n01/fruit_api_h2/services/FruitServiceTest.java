package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repositories.FruitRepository;
import cat.itacademy.s04.t02.n02.fruit.exceptions.ProviderNotFoundException;
import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import cat.itacademy.s04.t02.n02.fruit.repositories.ProviderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FruitServiceTest {

    @Mock
    private FruitRepository fruitRepository;

    @Mock
    private ProviderRepository providerRepository;

    @InjectMocks
    private FruitService fruitService;

    @Test
    void createFruit_ShouldReturnFruitQuery() {
        CreateFruitCommand command = new CreateFruitCommand("Apple", 2, 1L);
        Provider provider = new Provider();
        Fruit fruit = new Fruit("Apple", 2, provider);
        fruit.setId(1L);

        when(providerRepository.findById(1L)).thenReturn(Optional.of(provider));
        when(fruitRepository.save(any(Fruit.class))).thenReturn(fruit);

        FruitQuery result = fruitService.createFruit(command);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Apple", result.name());
        verify(fruitRepository).save(any(Fruit.class));
    }

    @Test
    void createFruit_ShouldThrowException_WhenProviderNotFound() {
        CreateFruitCommand command = new CreateFruitCommand("Apple", 2, 1L);
        when(providerRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ProviderNotFoundException.class, () -> fruitService.createFruit(command));
    }

    @Test
    void getFruitById_ShouldReturnFruitQuery() {
        Fruit fruit = new Fruit("Banana", 1, null);
        fruit.setId(1L);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));

        FruitQuery result = fruitService.getFruitById(1L);

        assertEquals("Banana", result.name());
    }

    @Test
    void getFruitById_ShouldThrowException_WhenNotFound() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(FruitNotFoundException.class, () -> fruitService.getFruitById(1L));
    }

    @Test
    void getFruits_ShouldReturnList() {
        List<Fruit> fruits = List.of(new Fruit("Apple", 2, null), new Fruit("Orange", 3, null));
        when(fruitRepository.findAll()).thenReturn(fruits);

        FruitListQuery result = fruitService.getFruits();

        assertEquals(2, result.total());
    }

    @Test
    void updateFruit_ShouldReturnUpdatedFruitQuery() {
        UpdateFruitCommand command = new UpdateFruitCommand("Apple Red", 3);
        Fruit fruit = new Fruit("Apple", 2, null);
        fruit.setId(1L);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));
        when(fruitRepository.save(any(Fruit.class))).thenReturn(fruit);

        FruitQuery result = fruitService.updateFruit(1L, command);

        assertEquals("Apple Red", result.name());
        assertEquals(3, result.weightInKilos());
    }

    @Test
    void deleteFruit_ShouldInvokeRepositoryDelete() {
        Fruit fruit = new Fruit("Apple", 2, null);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));

        fruitService.deleteFruit(1L);

        verify(fruitRepository, times(1)).deleteById(1L);
    }
}