package cm.immo.frontend.controller;

import cm.immo.backend.service.api.PropertyService;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.enums.PropertyType;
import cm.immo.common.exceptions.BusinessException;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/** JSF ViewScoped backing bean for Property management screens. */
@Named("propertyController")
@ViewScoped
public class PropertyController implements Serializable {

    @Inject private PropertyService propertyService;

    private List<PropertyDTO> properties;
    private PropertyDTO newProperty;

    @PostConstruct
    public void init() { newProperty = new PropertyDTO(); loadProperties(); }

    public void loadProperties() { properties = propertyService.getAllProperties(); }

    public String saveProperty() {
        try {
            if (newProperty.getId() == null) {
                propertyService.createProperty(newProperty);
                addInfo("Bien enregistré avec succès.");
            } else {
                propertyService.updateProperty(newProperty.getId(), newProperty);
                addInfo("Bien mis à jour avec succès.");
            }
            newProperty = new PropertyDTO();
            loadProperties();
            return "list?faces-redirect=true";
        } catch (BusinessException e) { addError("Erreur : " + e.getMessage()); return null; }
    }

    public void deleteProperty(Long id) {
        try { propertyService.deleteProperty(id); addInfo("Bien supprimé."); loadProperties(); }
        catch (BusinessException e) { addError("Erreur : " + e.getMessage()); }
    }

    public void prepareEdit(PropertyDTO dto) { this.newProperty = dto; }

    private void addInfo(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null));
    }
    private void addError(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, null));
    }

    public PropertyType[]   getPropertyTypes()     { return PropertyType.values(); }
    public PropertyStatus[] getPropertyStatuses()  { return PropertyStatus.values(); }
    public List<PropertyDTO> getProperties()       { return properties; }
    public PropertyDTO getNewProperty()            { return newProperty; }
    public void setNewProperty(PropertyDTO p)      { this.newProperty = p; }
}
