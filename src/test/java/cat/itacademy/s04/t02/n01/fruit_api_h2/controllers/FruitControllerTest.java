package cat.itacademy.s04.t02.n01.fruit_api_h2.controllers;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.services.IFruitService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FruitControllerTest {

    @Mock
    private IFruitService fruitService;

    @InjectMocks
    private FruitController fruitController;

    @Test
    void createFruit_ShouldReturnCreatedStatus() {
        CreateFruitCommand command = new CreateFruitCommand("Manzana", 2, 1L);
        FruitQuery expectedResponse = new FruitQuery(1L, "Manzana", 2);
        when(fruitService.createFruit(any(CreateFruitCommand.class))).thenReturn(expectedResponse);

        ResponseEntity<FruitQuery> result = fruitController.createFruit(command);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("Manzana", result.getBody().name());
        verify(fruitService, times(1)).createFruit(command);
    }

    @Test
    void getFruitById_ShouldReturnOkStatus() {
        FruitQuery expectedResponse = new FruitQuery(1L, "Pera", 1);
        when(fruitService.getFruitById(1L)).thenReturn(expectedResponse);

        ResponseEntity<FruitQuery> result = fruitController.getFruitById(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Pera", result.getBody().name());
    }

    @Test
    void getFruits_ShouldReturnList() {
        FruitListQuery expectedResponse = new FruitListQuery(
                List.of(new FruitQuery(1L, "Plátano", 3)), 1
        );
        when(fruitService.getFruits()).thenReturn(expectedResponse);

        ResponseEntity<FruitListQuery> result = fruitController.getFruits();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(1, result.getBody().total());
    }

    @Test
    void updateFruit_ShouldReturnUpdatedFruit() {
        UpdateFruitCommand command = new UpdateFruitCommand("Naranja", 5);
        FruitQuery expectedResponse = new FruitQuery(1L, "Naranja", 5);
        when(fruitService.updateFruit(eq(1L), any(UpdateFruitCommand.class))).thenReturn(expectedResponse);

        ResponseEntity<FruitQuery> result = fruitController.updateFruit(1L, command);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Naranja", result.getBody().name());
    }

    @Test
    void deleteFruit_ShouldReturnNoContent() {
        ResponseEntity<Void> result = fruitController.deleteFruit(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(fruitService, times(1)).deleteFruit(1L);
    }
}