package cat.tecnocampus.AwayMissionTest.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity
public class Trigger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @ManyToMany(mappedBy = "triggers")
    @JsonIgnore
    private List<UnitType> users;

    public Trigger(){

    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public List<UnitType> getUsers() {
        return users;
    }

    public void addUser(UnitType unitType){
        this.users.add(unitType);
    }

}
