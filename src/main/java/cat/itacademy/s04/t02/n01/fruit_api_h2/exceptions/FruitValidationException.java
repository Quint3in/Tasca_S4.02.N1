package cat.itacademy.s04.t02.n01.fruit_api_h2.exceptions;

public class FruitValidationException extends RuntimeException {
    public FruitValidationException(String message) {
        super(message);
    }
}
