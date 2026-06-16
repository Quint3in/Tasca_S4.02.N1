package cat.itacademy.s04.t02.n02.fruit.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "provider")
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Provider name cannot be blank")
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank(message = "Provider country cannot be blank")
    @Column(nullable = false)
    private String country;

    public Provider() {
    }

    public Provider(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public Provider(Long id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
