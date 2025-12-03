package entitie;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductBacklog {
    @Id
    private int id;
    private String title;
    private String description;
    


}
