package ua.opnu.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "equipment")
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String condition;
    private Boolean available;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @OneToMany(mappedBy = "equipment")
    @JsonIgnore
    private List<Rental> rentals;

    @ManyToMany
    @JoinTable(
            name = "equipment_category_mapping",
            joinColumns = @JoinColumn(name = "equipment_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<EquipmentCategory> categories;

    public Equipment() {}

    public Equipment(String name, String description, String condition, Boolean available) {
        this.name = name;
        this.description = description;
        this.condition = condition;
        this.available = available;
    }

    // Гетери та сетери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }
    public List<EquipmentCategory> getCategories() { return categories; }
    public void setCategories(List<EquipmentCategory> categories) { this.categories = categories; }
}