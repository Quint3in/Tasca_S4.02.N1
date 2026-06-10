package cat.itacademy.s04.t02.n01.fruit_api_h2.dtos;

import java.util.List;

public record FruitListQuery(
        List<FruitQuery> fruits,
        int total
) {
}
