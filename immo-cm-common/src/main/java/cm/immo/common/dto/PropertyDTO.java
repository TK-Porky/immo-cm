package cm.immo.common.dto;

import cm.immo.common.enums.PropertyType;
import cm.immo.common.enums.PropertyStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO pour un bien immobilier — utilisé entre les couches backend et frontend. */
public class PropertyDTO implements Serializable {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 200, message = "Le titre ne doit pas dépasser 200 caractères")
    private String title;

    private String description;

    @NotNull(message = "Le type de bien est obligatoire")
    private PropertyType type;

    private PropertyStatus status;

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être supérieur à zéro")
    private BigDecimal priceXAF;   // Prix en FCFA (XAF)

    @NotBlank(message = "La ville est obligatoire")
    @Size(max = 100, message = "La ville ne doit pas dépasser 100 caractères")
    private String city;           // ex. Yaoundé, Douala

    @Size(max = 150, message = "Le quartier ne doit pas dépasser 150 caractères")
    private String district;

    @Size(max = 300, message = "L'adresse ne doit pas dépasser 300 caractères")
    private String address;

    @Positive(message = "La surface doit être positive")
    private Double surfaceM2;

    @PositiveOrZero(message = "Le nombre de pièces doit être positif ou nul")
    private Integer rooms;

    private String ownerFullName;  // lecture seule
    private String agentFullName;  // lecture seule

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Accessors ───────────────────────────────────────────────────────────

    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }
    public String getTitle()                   { return title; }
    public void setTitle(String t)             { this.title = t; }
    public String getDescription()             { return description; }
    public void setDescription(String d)       { this.description = d; }
    public PropertyType getType()              { return type; }
    public void setType(PropertyType t)        { this.type = t; }
    public PropertyStatus getStatus()          { return status; }
    public void setStatus(PropertyStatus s)    { this.status = s; }
    public BigDecimal getPriceXAF()            { return priceXAF; }
    public void setPriceXAF(BigDecimal p)      { this.priceXAF = p; }
    public String getCity()                    { return city; }
    public void setCity(String c)              { this.city = c; }
    public String getDistrict()                { return district; }
    public void setDistrict(String d)          { this.district = d; }
    public String getAddress()                 { return address; }
    public void setAddress(String a)           { this.address = a; }
    public Double getSurfaceM2()               { return surfaceM2; }
    public void setSurfaceM2(Double s)         { this.surfaceM2 = s; }
    public Integer getRooms()                  { return rooms; }
    public void setRooms(Integer r)            { this.rooms = r; }
    public String getOwnerFullName()           { return ownerFullName; }
    public void setOwnerFullName(String o)     { this.ownerFullName = o; }
    public String getAgentFullName()           { return agentFullName; }
    public void setAgentFullName(String a)     { this.agentFullName = a; }
    public LocalDateTime getCreatedAt()        { return createdAt; }
    public void setCreatedAt(LocalDateTime ca)  { this.createdAt = ca; }
    public LocalDateTime getUpdatedAt()        { return updatedAt; }
    public void setUpdatedAt(LocalDateTime ua)  { this.updatedAt = ua; }
}
