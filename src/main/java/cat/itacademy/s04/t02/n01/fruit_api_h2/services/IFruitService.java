package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.CreateFruitCommand;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitListQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.FruitQuery;
import cat.itacademy.s04.t02.n01.fruit_api_h2.dtos.UpdateFruitCommand;

public interface IFruitService {
    FruitQuery createFruit(CreateFruitCommand request);
    
    FruitQuery getFruitById(Long id);
    
    FruitListQuery getFruits();
    
    FruitQuery updateFruit(Long id, UpdateFruitCommand request);
    
    void deleteFruit(Long id);
}
