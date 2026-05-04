package cm.immo.common.dto;

import cm.immo.common.enums.PropertyType;
import cm.immo.common.enums.PropertyStatus;
import java.io.Serializable;
import java.math.BigDecimal;

/** DTO for a real estate property — used between backend and frontend layers. */
public class PropertyDTO implements Serializable {
    private Long id;
    private String title;
    private String description;
    private PropertyType type;
    private PropertyStatus status;
    private BigDecimal priceXAF;   // Price in FCFA (XAF)
    private String city;           // e.g. Yaoundé, Douala
    private String district;
    private String address;
    private Double surfaceM2;
    private Integer rooms;
    private String ownerFullName;

    public Long getId()                   { return id; }
    public void setId(Long id)            { this.id = id; }
    public String getTitle()              { return title; }
    public void setTitle(String t)        { this.title = t; }
    public String getDescription()        { return description; }
    public void setDescription(String d)  { this.description = d; }
    public PropertyType getType()         { return type; }
    public void setType(PropertyType t)   { this.type = t; }
    public PropertyStatus getStatus()     { return status; }
    public void setStatus(PropertyStatus s){ this.status = s; }
    public BigDecimal getPriceXAF()       { return priceXAF; }
    public void setPriceXAF(BigDecimal p) { this.priceXAF = p; }
    public String getCity()               { return city; }
    public void setCity(String c)         { this.city = c; }
    public String getDistrict()           { return district; }
    public void setDistrict(String d)     { this.district = d; }
    public String getAddress()            { return address; }
    public void setAddress(String a)      { this.address = a; }
    public Double getSurfaceM2()          { return surfaceM2; }
    public void setSurfaceM2(Double s)    { this.surfaceM2 = s; }
    public Integer getRooms()             { return rooms; }
    public void setRooms(Integer r)       { this.rooms = r; }
    public String getOwnerFullName()      { return ownerFullName; }
    public void setOwnerFullName(String o){ this.ownerFullName = o; }
}
