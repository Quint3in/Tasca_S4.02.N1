package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitValidationException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.models.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repositories.FruitRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FruitServiceTest {

    @Mock
    private FruitRepository fruitRepository;

    @InjectMocks
    private FruitService fruitService;

    @Test
    void createFruitShouldSaveFruitAndReturnResponse() {
        CreateFruitCommand request = new CreateFruitCommand("Apple", 2);
        Fruit savedFruit = new Fruit(1L, "Apple", 2);

        when(fruitRepository.save(any(Fruit.class))).thenReturn(savedFruit);

        FruitQuery response = fruitService.createFruit(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Apple");
        assertThat(response.weightInKilos()).isEqualTo(2);

        ArgumentCaptor<Fruit> fruitCaptor = ArgumentCaptor.forClass(Fruit.class);
        verify(fruitRepository).save(fruitCaptor.capture());
        assertThat(fruitCaptor.getValue().getName()).isEqualTo("Apple");
        assertThat(fruitCaptor.getValue().getWeightInKilos()).isEqualTo(2);
    }

    @Test
    void createFruitShouldRejectNullRequest() {
        assertThatThrownBy(() -> fruitService.createFruit(null))
                .isInstanceOf(FruitValidationException.class)
                .hasMessage("New fruit cannot be null.");
    }

    @Test
    void getFruitByIdShouldReturnFruitWhenExists() {
        Fruit fruit = new Fruit(1L, "Apple", 2);

        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));

        FruitQuery response = fruitService.getFruitById(1L);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Apple");
        assertThat(response.weightInKilos()).isEqualTo(2);
        verify(fruitRepository).findById(1L);
    }

    @Test
    void getFruitByIdShouldThrowExceptionWhenNotFound() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> fruitService.getFruitById(1L))
                .isInstanceOf(FruitNotFoundException.class)
                .hasMessage("Fruit not found with id: 1");
    }

    @Test
    void getFruitsShouldReturnAllFruits() {
        List<Fruit> fruits = List.of(
                new Fruit(1L, "Apple", 2),
                new Fruit(2L, "Banana", 3),
                new Fruit(3L, "Orange", 1)
        );

        when(fruitRepository.findAll()).thenReturn(fruits);

        FruitListQuery response = fruitService.getFruits();

        assertThat(response.fruits()).hasSize(3);
        assertThat(response.total()).isEqualTo(3);
        assertThat(response.fruits().get(0).name()).isEqualTo("Apple");
        assertThat(response.fruits().get(1).name()).isEqualTo("Banana");
        assertThat(response.fruits().get(2).name()).isEqualTo("Orange");
        verify(fruitRepository).findAll();
    }

    @Test
    void getFruitsShouldReturnEmptyListWhenNoFruits() {
        when(fruitRepository.findAll()).thenReturn(List.of());

        FruitListQuery response = fruitService.getFruits();

        assertThat(response.fruits()).isEmpty();
        assertThat(response.total()).isEqualTo(0);
    }

    @Test
    void updateFruitShouldUpdateAndReturnFruit() {
        Fruit existingFruit = new Fruit(1L, "Apple", 2);
        Fruit updatedFruit = new Fruit(1L, "Orange", 3);
        UpdateFruitCommand request = new UpdateFruitCommand("Orange", 3);

        when(fruitRepository.findById(1L)).thenReturn(Optional.of(existingFruit));
        when(fruitRepository.save(any(Fruit.class))).thenReturn(updatedFruit);

        FruitQuery response = fruitService.updateFruit(1L, request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Orange");
        assertThat(response.weightInKilos()).isEqualTo(3);

        verify(fruitRepository).findById(1L);
        verify(fruitRepository).save(any(Fruit.class));
    }

    @Test
    void updateFruitShouldThrowExceptionWhenNotFound() {
        UpdateFruitCommand request = new UpdateFruitCommand("Orange", 3);

        when(fruitRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> fruitService.updateFruit(1L, request))
                .isInstanceOf(FruitNotFoundException.class)
                .hasMessage("Fruit not found with id: 1");
    }

    @Test
    void deleteFruitShouldDeleteFruitWhenExists() {
        Fruit fruit = new Fruit(1L, "Apple", 2);

        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));

        fruitService.deleteFruit(1L);

        verify(fruitRepository).findById(1L);
        verify(fruitRepository).deleteById(1L);
    }

    @Test
    void deleteFruitShouldThrowExceptionWhenNotFound() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> fruitService.deleteFruit(1L))
                .isInstanceOf(FruitNotFoundException.class)
                .hasMessage("Fruit not found with id: 1");
    }
}
