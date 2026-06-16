package cat.itacademy.s04.t02.n01.fruit_api_h2.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateFruitCommand(
        @NotBlank(message = "Fruit name is required")
        String name,

        @NotNull(message = "Fruit weight is required")
        @Positive(message = "Fruit weight must be positive")
        Integer weightInKilos,

        @NotNull(message = "Provider ID is required")
        Long providerId
) {
}
