package cm.immo.backend.entity;

import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.enums.PropertyType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA entity representing a real estate property.
 */
@Entity
@Table(name = "properties")
@NamedQueries({
    @NamedQuery(name = Property.FIND_ALL,       query = "SELECT p FROM Property p ORDER BY p.createdAt DESC"),
    @NamedQuery(name = Property.FIND_BY_CITY,   query = "SELECT p FROM Property p WHERE p.city = :city"),
    @NamedQuery(name = Property.FIND_BY_STATUS, query = "SELECT p FROM Property p WHERE p.status = :status")
})
public class Property implements Serializable {

    public static final String FIND_ALL       = "Property.findAll";
    public static final String FIND_BY_CITY   = "Property.findByCity";
    public static final String FIND_BY_STATUS = "Property.findByStatus";

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PropertyType type;

    @NotNull @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PropertyStatus status = PropertyStatus.AVAILABLE;

    @NotNull @DecimalMin("0.0")
    @Column(name = "price_xaf", nullable = false, precision = 15, scale = 2)
    private BigDecimal priceXAF;

    @NotBlank @Column(nullable = false, length = 100)
    private String city;

    @Column(length = 150)
    private String district;

    @Column(length = 300)
    private String address;

    @Positive @Column(name = "surface_m2")
    private Double surfaceM2;

    @PositiveOrZero
    private Integer rooms;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private Client owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist void onPrePersist() { createdAt = updatedAt = LocalDateTime.now(); }
    @PreUpdate  void onPreUpdate()  { updatedAt = LocalDateTime.now(); }

    public Long getId()              { return id; }
    public String getTitle()         { return title; }
    public void setTitle(String t)   { this.title = t; }
    public String getDescription()   { return description; }
    public void setDescription(String d){ this.description = d; }
    public PropertyType getType()    { return type; }
    public void setType(PropertyType t){ this.type = t; }
    public PropertyStatus getStatus(){ return status; }
    public void setStatus(PropertyStatus s){ this.status = s; }
    public BigDecimal getPriceXAF()  { return priceXAF; }
    public void setPriceXAF(BigDecimal p){ this.priceXAF = p; }
    public String getCity()          { return city; }
    public void setCity(String c)    { this.city = c; }
    public String getDistrict()      { return district; }
    public void setDistrict(String d){ this.district = d; }
    public String getAddress()       { return address; }
    public void setAddress(String a) { this.address = a; }
    public Double getSurfaceM2()     { return surfaceM2; }
    public void setSurfaceM2(Double s){ this.surfaceM2 = s; }
    public Integer getRooms()        { return rooms; }
    public void setRooms(Integer r)  { this.rooms = r; }
    public Client getOwner()         { return owner; }
    public void setOwner(Client o)   { this.owner = o; }
    public Agent getAgent()          { return agent; }
    public void setAgent(Agent a)    { this.agent = a; }
    public LocalDateTime getCreatedAt(){ return createdAt; }
    public LocalDateTime getUpdatedAt(){ return updatedAt; }
}
