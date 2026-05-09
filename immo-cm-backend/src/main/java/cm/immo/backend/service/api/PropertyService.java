package cm.immo.backend.service.api;

import cm.immo.common.dto.PagedResult;
import cm.immo.common.dto.PropertyDTO;
import cm.immo.common.enums.PropertyStatus;
import cm.immo.common.exceptions.BusinessException;
import jakarta.ejb.Local;
import java.util.List;

/** Contrat de service métier pour les biens immobiliers. */
@Local
public interface PropertyService {
    PropertyDTO createProperty(PropertyDTO dto) throws BusinessException;
    PropertyDTO updateProperty(Long id, PropertyDTO dto) throws BusinessException;
    void deleteProperty(Long id) throws BusinessException;
    PropertyDTO getPropertyById(Long id) throws BusinessException;
    List<PropertyDTO> getAllProperties();
    PagedResult<PropertyDTO> getAllProperties(int page, int pageSize);
    List<PropertyDTO> getPropertiesByCity(String city);
    List<PropertyDTO> getPropertiesByStatus(PropertyStatus status);
    PropertyDTO updateStatus(Long id, PropertyStatus newStatus) throws BusinessException;
}
