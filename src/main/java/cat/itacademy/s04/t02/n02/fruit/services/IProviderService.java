package cat.itacademy.s04.t02.n02.fruit.services;

import cat.itacademy.s04.t02.n02.fruit.dtos.CreateProviderCommand;
import cat.itacademy.s04.t02.n02.fruit.dtos.ProviderQuery;
import cat.itacademy.s04.t02.n02.fruit.dtos.UpdateProviderCommand;
import java.util.List;
import java.util.Optional;

public interface IProviderService {
    ProviderQuery createProvider(CreateProviderCommand command);
    ProviderQuery getProviderById(Long id);
    List<ProviderQuery> getAllProviders();
    ProviderQuery updateProvider(Long id, UpdateProviderCommand command);
    void deleteProvider(Long id);
}
