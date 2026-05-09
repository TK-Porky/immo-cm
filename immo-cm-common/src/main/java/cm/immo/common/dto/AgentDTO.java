package cm.immo.common.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** DTO pour un agent immobilier. */
public class AgentDTO implements Serializable {

    private Long id;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 100, message = "Le prénom ne doit pas dépasser 100 caractères")
    private String firstName;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String lastName;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    @Size(max = 150, message = "L'email ne doit pas dépasser 150 caractères")
    private String email;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères")
    private String phone;

    @Size(max = 50, message = "Le numéro de licence ne doit pas dépasser 50 caractères")
    private String licenseNumber;

    private LocalDate hireDate;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Accessors ───────────────────────────────────────────────────────────

    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }
    public String getFirstName()               { return firstName; }
    public void setFirstName(String firstName)  { this.firstName = firstName; }
    public String getLastName()                { return lastName; }
    public void setLastName(String lastName)    { this.lastName = lastName; }
    public String getEmail()                   { return email; }
    public void setEmail(String email)         { this.email = email; }
    public String getPhone()                   { return phone; }
    public void setPhone(String phone)         { this.phone = phone; }
    public String getLicenseNumber()            { return licenseNumber; }
    public void setLicenseNumber(String ln)    { this.licenseNumber = ln; }
    public LocalDate getHireDate()             { return hireDate; }
    public void setHireDate(LocalDate hd)      { this.hireDate = hd; }
    public LocalDateTime getCreatedAt()        { return createdAt; }
    public void setCreatedAt(LocalDateTime ca)  { this.createdAt = ca; }
    public LocalDateTime getUpdatedAt()        { return updatedAt; }
    public void setUpdatedAt(LocalDateTime ua)  { this.updatedAt = ua; }
}
