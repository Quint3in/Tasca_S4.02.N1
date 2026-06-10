package cat.itacademy.s04.t02.n01.fruit_api_h2.controllers;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.services.IFruitService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FruitController.class)
class FruitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IFruitService fruitService;

    @Test
    void createFruitShouldReturnCreatedFruit() throws Exception {
        CreateFruitCommand request = new CreateFruitCommand("Apple", 2);
        FruitQuery response = new FruitQuery(1L, "Apple", 2);

        when(fruitService.createFruit(any(CreateFruitCommand.class))).thenReturn(response);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Apple",
                                  "weightInKilos": 2
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/fruits/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Apple"))
                .andExpect(jsonPath("$.weightInKilos").value(2));
    }

    @Test
    void createFruitShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        CreateFruitCommand request = new CreateFruitCommand("", 0);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "weightInKilos": 0
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Invalid request body"))
                .andExpect(jsonPath("$.fieldErrors.name").value("Fruit name is required"))
                .andExpect(jsonPath("$.fieldErrors.weightInKilos").value("Fruit weight must be positive"));
    }

    @Test
    void getFruitByIdShouldReturnFruit() throws Exception {
        FruitQuery response = new FruitQuery(1L, "Apple", 2);

        when(fruitService.getFruitById(1L)).thenReturn(response);

        mockMvc.perform(get("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Apple"))
                .andExpect(jsonPath("$.weightInKilos").value(2));

        verify(fruitService).getFruitById(1L);
    }

    @Test
    void getFruitByIdShouldReturnNotFoundWhenFruitDoesNotExist() throws Exception {
        when(fruitService.getFruitById(1L))
                .thenThrow(new FruitNotFoundException("Fruit not found with id: 1"));

        mockMvc.perform(get("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Fruit not found with id: 1"));
    }

    @Test
    void getFruitsShouldReturnAllFruits() throws Exception {
        FruitListQuery response = new FruitListQuery(
                List.of(
                        new FruitQuery(1L, "Apple", 2),
                        new FruitQuery(2L, "Banana", 3),
                        new FruitQuery(3L, "Orange", 1)
                ),
                3
        );

        when(fruitService.getFruits()).thenReturn(response);

        mockMvc.perform(get("/fruits")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fruits").isArray())
                .andExpect(jsonPath("$.fruits[0].name").value("Apple"))
                .andExpect(jsonPath("$.fruits[1].name").value("Banana"))
                .andExpect(jsonPath("$.fruits[2].name").value("Orange"))
                .andExpect(jsonPath("$.total").value(3));

        verify(fruitService).getFruits();
    }

    @Test
    void updateFruitShouldReturnUpdatedFruit() throws Exception {
        UpdateFruitCommand request = new UpdateFruitCommand("Orange", 3);
        FruitQuery response = new FruitQuery(1L, "Orange", 3);

        when(fruitService.updateFruit(eq(1L), any(UpdateFruitCommand.class))).thenReturn(response);

        mockMvc.perform(put("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Orange",
                                  "weightInKilos": 3
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Orange"))
                .andExpect(jsonPath("$.weightInKilos").value(3));

        verify(fruitService).updateFruit(eq(1L), any(UpdateFruitCommand.class));
    }

    @Test
    void updateFruitShouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        mockMvc.perform(put("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "weightInKilos": -1
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Invalid request body"));
    }

    @Test
    void updateFruitShouldReturnNotFoundWhenFruitDoesNotExist() throws Exception {
        when(fruitService.updateFruit(eq(1L), any(UpdateFruitCommand.class)))
                .thenThrow(new FruitNotFoundException("Fruit not found with id: 1"));

        mockMvc.perform(put("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Orange",
                                  "weightInKilos": 3
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Fruit not found with id: 1"));
    }

    @Test
    void deleteFruitShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(fruitService).deleteFruit(1L);
    }

    @Test
    void deleteFruitShouldReturnNotFoundWhenFruitDoesNotExist() throws Exception {
        doThrow(new FruitNotFoundException("Fruit not found with id: 1"))
                .when(fruitService).deleteFruit(1L);

        mockMvc.perform(delete("/fruits/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Fruit not found with id: 1"));
    }
}
