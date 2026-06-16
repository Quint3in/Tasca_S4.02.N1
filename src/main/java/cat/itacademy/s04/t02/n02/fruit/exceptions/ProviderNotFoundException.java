package cat.itacademy.s04.t02.n02.fruit.exceptions;

public class ProviderNotFoundException extends RuntimeException {

    public ProviderNotFoundException(Long id) {
        super("Provider with ID " + id + " not found");
    }

    public ProviderNotFoundException(String message) {
        super(message);
    }
}
