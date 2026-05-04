package cm.immo.backend.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "clients")
public class Client implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    @Column(name = "last_name",  nullable = false, length = 100)
    private String lastName;
    @Column(unique = true, nullable = false, length = 150)
    private String email;
    @Column(length = 20)
    private String phone;

    public Long getId()             { return id; }
    public String getFirstName()    { return firstName; }
    public void setFirstName(String f){ this.firstName = f; }
    public String getLastName()     { return lastName; }
    public void setLastName(String l){ this.lastName = l; }
    public String getEmail()        { return email; }
    public void setEmail(String e)  { this.email = e; }
    public String getPhone()        { return phone; }
    public void setPhone(String p)  { this.phone = p; }
}
