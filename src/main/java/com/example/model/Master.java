package com.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;
import java.util.List;

@Entity
@Data
@XmlRootElement
public class Master
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false)
    private String name;

    @Min(value = 1000, message = "Birth year must be at least 1000")
    @Max(value = 2100, message = "Birth year must be no more than 2100")
    private int birthYear;

    @OneToMany(mappedBy = "master", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Telecast> telecasts;

    public Long getId() {return id ;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public int getBirthYear() {return birthYear;}
    public void setBirthYear(int birthYear) {this.birthYear = birthYear;}

    public List<Telecast> getTelecasts() {return telecasts;}
    public void setTelecasts(List<Telecast> telecasts) {this.telecasts = telecasts;}
}
