package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n02.fruit.dtos.CreateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.dtos.ProviderQuery;
import cat.itacademy.s04.t02.n02.fruit.dtos.UpdateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.exceptions.ProviderNotFoundException;
import cat.itacademy.s04.t02.n02.fruit.models.Provider;
import cat.itacademy.s04.t02.n02.fruit.repositories.ProviderRepository;
import cat.itacademy.s04.t02.n02.fruit.services.ProviderService;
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
class ProviderServiceTest {

    @Mock
    private ProviderRepository repository;

    @InjectMocks
    private ProviderService providerService;

    @Test
    void createProvider_ShouldReturnProviderQuery() {
        CreateProviderCommand command = new CreateProviderCommand("FruitCorp", "Spain");
        Provider provider = new Provider("FruitCorp", "Spain");
        provider.setId(1L);

        when(repository.existsByName("FruitCorp")).thenReturn(false);
        when(repository.save(any(Provider.class))).thenReturn(provider);

        ProviderQuery result = providerService.createProvider(command);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("FruitCorp", result.getName());
    }

    @Test
    void createProvider_ShouldThrowException_WhenNameExists() {
        CreateProviderCommand command = new CreateProviderCommand("ExistingCorp", "Spain");
        when(repository.existsByName("ExistingCorp")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> providerService.createProvider(command));
    }

    @Test
    void getProviderById_ShouldReturnProviderQuery() {
        Provider provider = new Provider("FruitCorp", "Spain");
        provider.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(provider));

        ProviderQuery result = providerService.getProviderById(1L);

        assertEquals("FruitCorp", result.getName());
    }

    @Test
    void getProviderById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ProviderNotFoundException.class, () -> providerService.getProviderById(1L));
    }

    @Test
    void getAllProviders_ShouldReturnList() {
        List<Provider> providers = List.of(
                new Provider("Corp1", "Spain"),
                new Provider("Corp2", "Italy")
        );
        when(repository.findAll()).thenReturn(providers);

        List<ProviderQuery> result = providerService.getAllProviders();

        assertEquals(2, result.size());
    }

    @Test
    void updateProvider_ShouldReturnUpdatedQuery() {
        UpdateProviderCommand command = new UpdateProviderCommand("UpdatedCorp", "France");
        Provider provider = new Provider("OldCorp", "Spain");
        provider.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(provider));
        when(repository.existsByName("UpdatedCorp")).thenReturn(false);
        when(repository.save(any(Provider.class))).thenReturn(provider);

        ProviderQuery result = providerService.updateProvider(1L, command);

        assertEquals("UpdatedCorp", result.getName());
        assertEquals("France", result.getCountry());
    }

    @Test
    void deleteProvider_ShouldInvokeRepository() {
        Provider provider = new Provider();
        when(repository.findById(1L)).thenReturn(Optional.of(provider));

        providerService.deleteProvider(1L);

        verify(repository, times(1)).deleteById(1L);
    }
}