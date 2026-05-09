package cm.immo.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité JPA représentant un client de l'agence immobilière.
 */
@Entity
@Table(name = "clients")
@NamedQueries({
    @NamedQuery(name = Client.FIND_ALL,      query = "SELECT c FROM Client c ORDER BY c.lastName ASC"),
    @NamedQuery(name = Client.FIND_BY_EMAIL, query = "SELECT c FROM Client c WHERE c.email = :email"),
    @NamedQuery(name = Client.COUNT_ALL,     query = "SELECT COUNT(c) FROM Client c")
})
public class Client extends BaseEntity {

    public static final String FIND_ALL      = "Client.findAll";
    public static final String FIND_BY_EMAIL = "Client.findByEmail";
    public static final String COUNT_ALL     = "Client.countAll";

    @NotBlank @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @NotBlank @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @NotBlank @Email @Size(max = 150)
    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Size(max = 20)
    @Column(length = 20)
    private String phone;

    @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY)
    private List<Property> ownedProperties = new ArrayList<>();

    // ── Accessors ───────────────────────────────────────────────────────────

    public String getFirstName()                     { return firstName; }
    public void setFirstName(String f)               { this.firstName = f; }
    public String getLastName()                      { return lastName; }
    public void setLastName(String l)                { this.lastName = l; }
    public String getEmail()                         { return email; }
    public void setEmail(String e)                   { this.email = e; }
    public String getPhone()                         { return phone; }
    public void setPhone(String p)                   { this.phone = p; }
    public List<Property> getOwnedProperties()       { return ownedProperties; }
    public void setOwnedProperties(List<Property> p) { this.ownedProperties = p; }
}
