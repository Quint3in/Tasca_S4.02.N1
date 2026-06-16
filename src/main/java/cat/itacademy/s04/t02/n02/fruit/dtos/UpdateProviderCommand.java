package cat.itacademy.s04.t02.n02.fruit.dtos;

import jakarta.validation.constraints.NotBlank;

public class UpdateProviderCommand {

    @NotBlank(message = "Provider name cannot be blank")
    private String name;

    @NotBlank(message = "Provider country cannot be blank")
    private String country;

    public UpdateProviderCommand() {
    }

    public UpdateProviderCommand(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
