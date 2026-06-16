package cat.itacademy.s04.t02.n02.fruit.controllers;

import cat.itacademy.s04.t02.n02.fruit.dtos.CreateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.dtos.ProviderQuery;
import cat.itacademy.s04.t02.n02.fruit.dtos.UpdateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.services.IProviderService;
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
class ProviderControllerTest {

    @Mock
    private IProviderService service;

    @InjectMocks
    private ProviderController providerController;

    @Test
    void createProvider_ShouldReturnCreatedStatus() {
        CreateProviderCommand command = new CreateProviderCommand("FruitCorp", "Spain");
        ProviderQuery expectedResponse = new ProviderQuery(1L, "FruitCorp", "Spain");
        when(service.createProvider(any(CreateProviderCommand.class))).thenReturn(expectedResponse);

        ResponseEntity<ProviderQuery> result = providerController.createProvider(command);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("FruitCorp", result.getBody().getName());
        verify(service, times(1)).createProvider(command);
    }

    @Test
    void getAllProviders_ShouldReturnOkStatus() {
        List<ProviderQuery> expectedResponse = List.of(
                new ProviderQuery(1L, "FruitCorp", "Spain"),
                new ProviderQuery(2L, "BioApple", "Italy")
        );
        when(service.getAllProviders()).thenReturn(expectedResponse);

        ResponseEntity<List<ProviderQuery>> result = providerController.getAllProviders();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(2, result.getBody().size());
    }

    @Test
    void getProviderById_ShouldReturnOkStatus() {
        ProviderQuery expectedResponse = new ProviderQuery(1L, "FruitCorp", "Spain");
        when(service.getProviderById(1L)).thenReturn(expectedResponse);

        ResponseEntity<ProviderQuery> result = providerController.getProviderById(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Spain", result.getBody().getCountry());
    }

    @Test
    void updateProvider_ShouldReturnUpdatedProvider() {
        UpdateProviderCommand command = new UpdateProviderCommand("FruitCorp Updated", "France");
        ProviderQuery expectedResponse = new ProviderQuery(1L, "FruitCorp Updated", "France");
        when(service.updateProvider(eq(1L), any(UpdateProviderCommand.class))).thenReturn(expectedResponse);

        ResponseEntity<ProviderQuery> result = providerController.updateProvider(1L, command);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("France", result.getBody().getCountry());
    }

    @Test
    void deleteProvider_ShouldReturnNoContent() {
        ResponseEntity<Void> result = providerController.deleteProvider(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(service, times(1)).deleteProvider(1L);
    }
}