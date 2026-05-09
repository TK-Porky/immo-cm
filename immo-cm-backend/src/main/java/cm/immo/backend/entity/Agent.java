package cm.immo.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité JPA représentant un agent immobilier.
 */
@Entity
@Table(name = "agents")
@NamedQueries({
    @NamedQuery(name = Agent.FIND_ALL,      query = "SELECT a FROM Agent a ORDER BY a.lastName ASC"),
    @NamedQuery(name = Agent.FIND_BY_EMAIL, query = "SELECT a FROM Agent a WHERE a.email = :email"),
    @NamedQuery(name = Agent.COUNT_ALL,     query = "SELECT COUNT(a) FROM Agent a")
})
public class Agent extends BaseEntity {

    public static final String FIND_ALL      = "Agent.findAll";
    public static final String FIND_BY_EMAIL = "Agent.findByEmail";
    public static final String COUNT_ALL     = "Agent.countAll";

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

    @Size(max = 50)
    @Column(name = "license_number", length = 50)
    private String licenseNumber;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @OneToMany(mappedBy = "agent", fetch = FetchType.LAZY)
    private List<Property> properties = new ArrayList<>();

    // ── Accessors ───────────────────────────────────────────────────────────

    public String getFirstName()               { return firstName; }
    public void setFirstName(String f)         { this.firstName = f; }
    public String getLastName()                { return lastName; }
    public void setLastName(String l)          { this.lastName = l; }
    public String getEmail()                   { return email; }
    public void setEmail(String e)             { this.email = e; }
    public String getPhone()                   { return phone; }
    public void setPhone(String p)             { this.phone = p; }
    public String getLicenseNumber()            { return licenseNumber; }
    public void setLicenseNumber(String ln)    { this.licenseNumber = ln; }
    public LocalDate getHireDate()             { return hireDate; }
    public void setHireDate(LocalDate hd)      { this.hireDate = hd; }
    public List<Property> getProperties()      { return properties; }
    public void setProperties(List<Property> p){ this.properties = p; }
}
